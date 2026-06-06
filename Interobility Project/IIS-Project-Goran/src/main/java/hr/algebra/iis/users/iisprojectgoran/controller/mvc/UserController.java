package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.configuration.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.ApiModeService;
import hr.algebra.iis.users.iisprojectgoran.service.CloudUserService;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final CloudUserService cloudUserService;
    private final UserService userService;
    private final ApiModeService apiModeService;

    @GetMapping("/users")
    public String users(HttpSession session, Model model) throws IOException {
        ApiMode mode = apiModeService.getMode(session);
        model.addAttribute("apiDescription", apiModeService.getApiDescription(mode));
        model.addAttribute("users", mode == ApiMode.ONLINE
                ? cloudUserService.getAllUsers()
                : userService.getAllUsers());
        return "users";
    }
}
