package org.examen02.todo;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.InetAddress;
import java.util.List;

@ApplicationScoped
public class AppLifecycle {

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8082")
    Integer appPort;

    @Inject
    @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.1")
    String consulHost;

    @Inject
    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    private String serviceId;

    public void init(@Observes StartupEvent event, Vertx vertx) {
        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient client = ConsulClient.create(vertx, options);
            String ipAddress = InetAddress.getLocalHost().getHostAddress();
            serviceId = "app-todo-%s:%d".formatted(ipAddress, appPort);

            var urlCheck = "http://%s:%d/todos/ping".formatted(ipAddress, appPort);

            CheckOptions checkOptions = new CheckOptions()
                    .setHttp(urlCheck)
                    .setInterval("10s")
                    .setDeregisterAfter("10s");

            var tags = List.of(
                    "traefik.enable=true",
                    "traefik.http.routers.router-app-todo.rule=PathPrefix(`/app-todo`)",
                    "traefik.http.routers.router-app-todo.middlewares=middlewares-todo",
                    "traefik.http.middlewares.middlewares-todo.stripprefix.prefixes=/app-todo"
            );

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName("app-todo")
                    .setId(serviceId)
                    .setAddress(ipAddress)
                    .setPort(appPort)
                    .setCheckOptions(checkOptions)
                    .setTags(tags);

            client.registerService(serviceOptions)
                    .onSuccess(it -> System.out.println("Servicio app-todo registrado en Consul ID: " + serviceId))
                    .onFailure(it -> System.out.println("Error al registrar app-todo en Consul: " + it.getMessage()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroy(@Observes ShutdownEvent event, Vertx vertx) {
        ConsulClientOptions options = new ConsulClientOptions()
                .setHost(consulHost)
                .setPort(consulPort);

        ConsulClient client = ConsulClient.create(vertx, options);
        client.deregisterService(serviceId)
                .onSuccess(it -> System.out.println("Servicio app-todo desregistrado de Consul ID: " + serviceId))
                .onFailure(it -> System.out.println("Error desregistrando app-todo de Consul: " + it.getMessage()));
    }
}
