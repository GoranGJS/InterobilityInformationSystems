package hr.algebra.iis.users.iisprojectgoran.grpc;

import hr.algebra.iis.users.iisprojectgoran.dto.DhmzWeatherFeedDto;
import hr.algebra.iis.users.iisprojectgoran.dto.WeatherReadingDto;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.GetWeatherFeedRequest;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherFeedResponse;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherReading;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherServiceGrpc;
import hr.algebra.iis.users.iisprojectgoran.service.DhmzWeatherService;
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
            List<WeatherReadingDto> readings = dhmzWeatherService.filterByCity(feed.readings(), request.getCity());

            WeatherFeedResponse response = WeatherFeedResponse.newBuilder()
                    .setUpdatedAt(feed.updatedAt())
                    .addAllReadings(readings.stream().map(WeatherGrpcService::toProto).toList())
                    .setTotalStations(feed.readings().size())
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
                .setCityName(reading.cityName())
                .setTemperature(reading.temperature())
                .setHumidity(reading.humidity())
                .setPressure(reading.pressure())
                .setWindDirection(reading.windDirection())
                .setWindSpeed(reading.windSpeed())
                .setCondition(reading.condition())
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
