package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.dto.SoapSearchResultDto;
import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.ApiModeService;
import hr.algebra.iis.users.iisprojectgoran.service.SoapSearchService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class SoapSearchController {

    private final SoapSearchService soapSearchService;
    private final ApiModeService apiModeService;

    @GetMapping("/soap-search")
    public String soapSearch(HttpSession session, Model model) {
        model.addAttribute("apiDescription", apiModeService.getApiDescription(apiModeService.getMode(session)));
        return "soap-search";
    }

    @PostMapping("/soap-search")
    public String search(
            @RequestParam String term,
            HttpSession session,
            Model model) throws IOException {
        ApiMode apiMode = apiModeService.getMode(session);
        model.addAttribute("apiDescription", apiModeService.getApiDescription(apiMode));
        model.addAttribute("term", term);

        SoapSearchResultDto result = soapSearchService.search(term, apiMode);
        model.addAttribute("generatedXml", result.generatedXml());

        if (!result.valid()) {
            model.addAttribute("validationErrors", result.validationErrors());
            model.addAttribute("users", result.users());
            return "soap-search";
        }

        model.addAttribute("users", result.users());
        return "soap-search";
    }
}
