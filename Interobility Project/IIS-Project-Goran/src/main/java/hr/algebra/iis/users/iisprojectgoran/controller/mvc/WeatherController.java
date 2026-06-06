package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.dto.WeatherReadingDto;
import hr.algebra.iis.users.iisprojectgoran.grpc.WeatherGrpcService;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.GetWeatherFeedRequest;
import hr.algebra.iis.users.iisprojectgoran.grpc.weather.WeatherServiceGrpc;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherServiceGrpc.WeatherServiceBlockingStub weatherServiceStub;

    @GetMapping("/weather")
    public String weather(@RequestParam(required = false) String city, Model model) {
        model.addAttribute("cityQuery", city == null ? "" : city);

        try {
            var feed = WeatherGrpcService.toFeedDto(weatherServiceStub.getWeatherFeed(
                    GetWeatherFeedRequest.newBuilder()
                            .setCity(city == null ? "" : city)
                            .build()
            ));

            model.addAttribute("updatedAt", feed.updatedAt());
            model.addAttribute("readings", feed.readings());
            model.addAttribute("totalStations", feed.totalStations());
        } catch (StatusRuntimeException exception) {
            model.addAttribute("errorMessage", "Unable to load DHMZ weather feed. Please try again later.");
            model.addAttribute("updatedAt", "Unavailable");
            model.addAttribute("readings", List.<WeatherReadingDto>of());
            model.addAttribute("totalStations", 0);
        }

        return "weather";
    }
}
