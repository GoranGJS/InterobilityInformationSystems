package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.dto.DataEntryResultDto;
import hr.algebra.iis.users.iisprojectgoran.service.DataEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Controller
@RequiredArgsConstructor
public class DataEntryController {

    private final DataEntryService dataEntryService;

    @GetMapping("/data-entry")
    public String dataEntry() {
        return "data-entry";
    }

    @PostMapping("/data-entry")
    public String upload(
            @RequestParam("jsonFile") MultipartFile jsonFile,
            @RequestParam("xmlFile") MultipartFile xmlFile,
            Model model) throws IOException {
        DataEntryResultDto result = dataEntryService.importUser(
                readFile(jsonFile),
                readFile(xmlFile)
        );

        if (result.success()) {
            model.addAttribute("successMessage", "User saved: " + result.savedUser().name());
        } else {
            model.addAttribute("errors", result.errors());
        }

        return "data-entry";
    }

    private String readFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return "";
        }
        return new String(file.getBytes(), StandardCharsets.UTF_8);
    }
}
