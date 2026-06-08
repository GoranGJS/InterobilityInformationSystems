package hr.algebra.iis.users.iisprojectgoran.weathergrpc;

import hr.algebra.iis.users.iisprojectgoran.grpc.weather.GetWeatherFeedRequest;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherFeedResponse;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherReading;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherServiceGrpc;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherGrpcService extends WeatherServiceGrpc.WeatherServiceImplBase {

    private final DhmzWeatherService dhmzWeatherService;

    @Override
    public void getWeatherFeed(GetWeatherFeedRequest request, StreamObserver<WeatherFeedResponse> responseObserver) {
        try {
            DhmzWeatherFeedDto feed = dhmzWeatherService.fetchWeatherFeed();
            List<WeatherReadingDto> readings = dhmzWeatherService.filterByCity(feed.getReadings(), request.getCity());

            WeatherFeedResponse response = WeatherFeedResponse.newBuilder()
                    .setUpdatedAt(feed.getUpdatedAt())
                    .addAllReadings(readings.stream().map(WeatherGrpcService::toProto).toList())
                    .setTotalStations(feed.getReadings().size())
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (IOException exception) {
            responseObserver.onError(
                    Status.UNAVAILABLE.withDescription("Unable to load DHMZ weather feed.").asRuntimeException()
            );
        }
    }

    public static DhmzWeatherFeedDto toFeedDto(WeatherFeedResponse response) {
        return new DhmzWeatherFeedDto(
                response.getUpdatedAt(),
                response.getReadingsList().stream().map(WeatherGrpcService::toDto).toList(),
                response.getTotalStations()
        );
    }

    private static WeatherReading toProto(WeatherReadingDto reading) {
        return WeatherReading.newBuilder()
                .setCityName(reading.getCityName())
                .setTemperature(reading.getTemperature())
                .setHumidity(reading.getHumidity())
                .setPressure(reading.getPressure())
                .setWindDirection(reading.getWindDirection())
                .setWindSpeed(reading.getWindSpeed())
                .setCondition(reading.getCondition())
                .build();
    }

    private static WeatherReadingDto toDto(WeatherReading reading) {
        return new WeatherReadingDto(
                reading.getCityName(),
                reading.getTemperature(),
                reading.getHumidity(),
                reading.getPressure(),
                reading.getWindDirection(),
                reading.getWindSpeed(),
                reading.getCondition()
        );
    }
}
