package hr.algebra.iis.users.iisprojectgoran.configuration;

import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherServiceGrpc;
import hr.algebra.iis.users.iisprojectgoran.soap.UserSoapEndpointImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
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
    WeatherServiceGrpc.WeatherServiceBlockingStub weatherServiceStub(GrpcChannelFactory channelFactory) {
        return WeatherServiceGrpc.newBlockingStub(channelFactory.createChannel("local"));
    }
}
