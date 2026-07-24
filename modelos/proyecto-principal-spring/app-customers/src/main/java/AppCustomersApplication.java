import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"db", "repos", "clients", "dtos", "rest"})
@EntityScan(basePackages = "db")
@EnableJpaRepositories(basePackages = "repos")
@EnableFeignClients(basePackages = "clients")
public class AppCustomersApplication {
    public static void main(String[] args) {
        SpringApplication.run(AppCustomersApplication.class, args);
    }
}
