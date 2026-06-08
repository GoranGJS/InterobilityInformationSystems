package hr.algebra.iis.users.iisprojectgoran.configuration;

import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherServiceGrpc;
import hr.algebra.iis.users.iisprojectgoran.soap.UserSoapEndpoint;
import hr.algebra.iis.users.iisprojectgoran.soap.UserSoapEndpointImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.GrpcChannelFactory;

@Configuration
public class CxfConfig {

    @Bean
    public Endpoint userSoapEndpoint(Bus bus, UserSoapEndpointImpl impl) {
        EndpointImpl endpoint = new EndpointImpl(bus, impl);
        endpoint.publish("/users");
        return endpoint;
    }

    @Bean
    public UserSoapEndpoint userSoapClient(
            @Value("${server.port:8080}") int port,
            @Value("${cxf.path:/ws}") String cxfPath) {
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(UserSoapEndpoint.class);
        factory.setAddress("http://127.0.0.1:" + port + cxfPath + "/users");
        return factory.create(UserSoapEndpoint.class);
    }

    @Bean
    WeatherServiceGrpc.WeatherServiceBlockingStub weatherServiceStub(GrpcChannelFactory channelFactory) {
        return WeatherServiceGrpc.newBlockingStub(channelFactory.createChannel("local"));
    }
}
