package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import hr.algebra.iis.users.iisprojectgoran.dto.DataEntryResultDto;
import hr.algebra.iis.users.iisprojectgoran.service.DataEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/data-entry")
@RequiredArgsConstructor
public class DataEntryRestController {

    private final DataEntryService dataEntryService;

    @PostMapping
    public ResponseEntity<DataEntryResultDto> upload(
            @RequestParam("jsonFile") MultipartFile jsonFile,
            @RequestParam("xmlFile") MultipartFile xmlFile) throws IOException {
        DataEntryResultDto result = dataEntryService.importUser(
                readFile(jsonFile),
                readFile(xmlFile)
        );

        if (result.success()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        }
        return ResponseEntity.badRequest().body(result);
    }

    private String readFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return "";
        }
        return new String(file.getBytes(), StandardCharsets.UTF_8);
    }
}
