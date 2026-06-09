package hr.algebra.iis.users.iisprojectgoran.configuration;

import hr.algebra.iis.users.iisprojectgoran.soap.UserSoapEndpointImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {

    // Publishes the SOAP service, HTTP POSTs to /ws/users are handled by Apache CXF
    @Bean
    public Endpoint userSoapEndpoint(Bus bus, UserSoapEndpointImpl impl) {
        EndpointImpl endpoint = new EndpointImpl(bus, impl);
        endpoint.publish("/users");
        return endpoint;
    }
}
