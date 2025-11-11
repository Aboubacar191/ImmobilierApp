package oi.projet.springboot.ImmobilierApp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "oi.projet.springboot.ImmobilierApp.models") // Ajoute cette ligne si ce n’est pas le cas
@EnableJpaRepositories(basePackages = "oi.projet.springboot.ImmobilierApp.repository")
public class ImmobilierAppApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext configurableApplicationContext =
				SpringApplication.run(ImmobilierAppApplication.class, args);

	}

}
