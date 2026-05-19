package ua.edu.kibit.lms;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import ua.edu.kibit.lms.dto.ProfileContactData;


@SpringBootApplication(scanBasePackages = "ua.edu.kibit.lms")
@EnableConfigurationProperties(value = {ProfileContactData.class})
@OpenAPIDefinition(
        info = @Info(
                title = "Lms service REST API Documentation",
                description = "Kibit Lms service REST API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "KIBIT",
                        email = "info@kibit.edu.ua",
                        url = "https://kibit.edu.ua/"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0.html"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Kibit Lms service REST API Documentation",
                url = "http://localhost:8081/swagger-ui/index.html"
        )

)
public class ProfileApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProfileApplication.class, args);
	}

}
