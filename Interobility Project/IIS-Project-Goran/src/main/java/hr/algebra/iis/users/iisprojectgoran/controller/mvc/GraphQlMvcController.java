package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.ApiModeService;
import hr.algebra.iis.users.iisprojectgoran.service.UserGraphQlService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class GraphQlMvcController {

    private final UserGraphQlService userGraphQlService;
    private final ApiModeService apiModeService;

    @GetMapping("/graphql-ui")
    public String graphqlUi(HttpSession session, Model model) throws IOException {
        ApiMode mode = apiModeService.getMode(session);
        model.addAttribute("apiDescription", apiModeService.getApiDescription(mode));
        model.addAttribute("users", userGraphQlService.getUsers(mode));
        model.addAttribute("offlineMode", mode == ApiMode.OFFLINE);
        return "graphql";
    }
}
