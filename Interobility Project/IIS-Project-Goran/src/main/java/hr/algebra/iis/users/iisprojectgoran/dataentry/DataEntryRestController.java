package hr.algebra.iis.users.iisprojectgoran.dataentry;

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

    private final ValidationService validationService;

    @PostMapping
    public ResponseEntity<DataEntryResultDto> upload(
            @RequestParam("jsonFile") MultipartFile jsonFile,
            @RequestParam("xmlFile") MultipartFile xmlFile) throws IOException {
        DataEntryResultDto result = validationService.importUser(
                readFile(jsonFile),
                readFile(xmlFile)
        );

        if (result.isSuccess()) {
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
