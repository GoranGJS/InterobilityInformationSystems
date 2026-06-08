package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.ApiModeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SoapSearchController {

    private final UserSoapEndpoint userSoapClient;
    private final ApiModeService apiModeService;

    public SoapSearchController(
            @Qualifier("userSoapClient") UserSoapEndpoint userSoapClient,
            ApiModeService apiModeService) {
        this.userSoapClient = userSoapClient;
        this.apiModeService = apiModeService;
    }

    @GetMapping("/soap-search")
    public String soapSearch(HttpSession session, Model model) {
        model.addAttribute("apiDescription", apiModeService.getApiDescription(apiModeService.getMode(session)));
        return "soap-search";
    }

    @PostMapping("/soap-search")
    public String search(
            @RequestParam String term,
            HttpSession session,
            Model model) {
        ApiMode apiMode = apiModeService.getMode(session);
        model.addAttribute("apiDescription", apiModeService.getApiDescription(apiMode));
        model.addAttribute("term", term);

        try {
            List<UserSoap> users = userSoapClient.searchUsers(term, apiMode.name());
            model.addAttribute("users", users);
        } catch (Exception exception) {
            model.addAttribute("errorMessage", exception.getMessage());
        }

        return "soap-search";
    }
}
