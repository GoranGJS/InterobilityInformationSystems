package hr.algebra.iis.users.iisprojectgoran.weathergrpc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DhmzWeatherFeedDto {
    private String updatedAt;
    private List<WeatherReadingDto> readings;
    private int totalStations;
}
