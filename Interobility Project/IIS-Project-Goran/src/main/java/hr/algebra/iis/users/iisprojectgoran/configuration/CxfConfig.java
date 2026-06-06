package hr.algebra.iis.users.iisprojectgoran.config;

import hr.algebra.iis.users.iisprojectgoran.soap.UserSoapEndpointImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {

    @Bean
    public Endpoint userSoapEndpoint(Bus bus, UserSoapEndpointImpl impl) {
        EndpointImpl endpoint = new EndpointImpl(bus, impl);
        endpoint.publish("/users");
        return endpoint;
    }
}
