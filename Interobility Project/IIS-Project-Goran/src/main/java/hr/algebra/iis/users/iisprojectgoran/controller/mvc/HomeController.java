package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.configuration.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.ApiModeService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ApiModeService apiModeService;

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(Authentication authentication, HttpSession session, Model model) {
        ApiMode currentMode = apiModeService.getMode(session);
        model.addAttribute("accessLevel", resolveAccessLevel(authentication));
        model.addAttribute("onlineStatus", apiModeService.getStatusLabel(currentMode));
        model.addAttribute("apiDescription", apiModeService.getApiDescription(currentMode));
        model.addAttribute("currentMode", currentMode);
        return "home";
    }

    @PostMapping("/home/api-mode")
    public String setApiMode(@RequestParam ApiMode mode, HttpSession session) {
        apiModeService.setMode(session, mode);
        return "redirect:/home";
    }

    @GetMapping("/data-entry")
    public String dataEntry() {
        return "data-entry";
    }

    @GetMapping("/soap-search")
    public String soapSearch() {
        return "soap-search";
    }

    private String resolveAccessLevel(Authentication authentication) {
        boolean isAdmin = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch("ROLE_ADMIN"::equals);
        return isAdmin ? "Full access" : "Read-only";
    }
}
