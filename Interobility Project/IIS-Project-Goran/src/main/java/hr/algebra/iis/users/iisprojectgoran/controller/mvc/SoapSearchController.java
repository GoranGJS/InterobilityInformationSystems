package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.ApiModeService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class SoapSearchController {

    private final ApiModeService apiModeService;

    @GetMapping("/soap-search")
    public String soapSearch(HttpSession session) {
        if (apiModeService.getMode(session) != ApiMode.ONLINE) {
            return "redirect:/home";
        }
        return "soap-search";
    }
}
