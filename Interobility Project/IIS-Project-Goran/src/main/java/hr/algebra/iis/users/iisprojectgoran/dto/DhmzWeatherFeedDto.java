package hr.algebra.iis.users.iisprojectgoran.dto;

import java.util.List;

public record DhmzWeatherFeedDto(
        String updatedAt,
        List<WeatherReadingDto> readings,
        int totalStations
) {
}
