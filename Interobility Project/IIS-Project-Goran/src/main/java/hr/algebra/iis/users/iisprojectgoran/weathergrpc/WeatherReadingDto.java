package hr.algebra.iis.users.iisprojectgoran.weathergrpc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WeatherReadingDto {
    private String cityName;
    private String temperature;
    private String humidity;
    private String pressure;
    private String windDirection;
    private String windSpeed;
    private String condition;
}
