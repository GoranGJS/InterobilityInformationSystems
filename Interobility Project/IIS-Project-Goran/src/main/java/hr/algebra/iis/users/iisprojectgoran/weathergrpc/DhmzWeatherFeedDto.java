package hr.algebra.iis.users.iisprojectgoran.weathergrpc;

import java.util.List;

public record DhmzWeatherFeedDto(
        String updatedAt,
        List<WeatherReadingDto> readings,
        int totalStations
) {
}
