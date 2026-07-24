import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"db", "repos", "rest"})
@EntityScan(basePackages = "db")
@EnableJpaRepositories(basePackages = "repos")
public class AppAuthorsApplication {
    public static void main(String[] args) {
        SpringApplication.run(AppAuthorsApplication.class, args);
    }
}
