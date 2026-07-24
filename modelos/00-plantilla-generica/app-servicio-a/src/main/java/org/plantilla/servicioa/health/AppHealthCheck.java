package org.plantilla.servicioa.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;

// Solo agregar si el examen pide HealthCheck
// Requiere dependencia: quarkus-smallrye-health

@Liveness
@ApplicationScoped
public class AppHealthCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        return HealthCheckResponse.up("Servicio A Microservice is Live");  // CAMBIAR nombre
    }
}
