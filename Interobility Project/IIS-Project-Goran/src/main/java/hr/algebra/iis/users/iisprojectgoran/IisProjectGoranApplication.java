package hr.algebra.iis.users.iisprojectgoran;

import hr.algebra.iis.users.iisprojectgoran.configuration.ApiModeProperties;
import hr.algebra.iis.users.iisprojectgoran.configuration.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({JwtProperties.class, ApiModeProperties.class})
public class IisProjectGoranApplication {

    public static void main(String[] args) {
        SpringApplication.run(IisProjectGoranApplication.class, args);
    }

}
