package hr.algebra.iis.users.iisprojectgoran.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.api")
public class ApiModeProperties {
    private ApiMode mode = ApiMode.OFFLINE;
}
