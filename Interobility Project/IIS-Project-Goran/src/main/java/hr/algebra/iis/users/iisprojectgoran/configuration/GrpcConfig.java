package hr.algebra.iis.users.iisprojectgoran.configuration;

import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherServiceGrpc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.GrpcChannelFactory;

@Configuration
public class GrpcConfig {

    //Creates the Spring gRPC client for weather service
    @Bean
    WeatherServiceGrpc.WeatherServiceBlockingStub weatherServiceStub(GrpcChannelFactory channelFactory) {
        return WeatherServiceGrpc.newBlockingStub(channelFactory.createChannel("local"));
    }
}
