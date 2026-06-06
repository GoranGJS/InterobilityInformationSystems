package hr.algebra.iis.users.iisprojectgoran.dto;

public record WeatherReadingDto(
        String cityName,
        String temperature,
        String humidity,
        String pressure,
        String windDirection,
        String windSpeed,
        String condition
) {
}
