package hr.algebra.iis.users.iisprojectgoran.dataentry;

import com.fasterxml.jackson.databind.ObjectMapper;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import hr.algebra.iis.users.iisprojectgoran.validation.SchemaValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ValidationService {

    private static final String JSON_SCHEMA_PATH = "schema/user.schema.json";
    private static final String XSD_PATH = "xsd/user.xsd";

    private final UserService userService;
    private final SchemaValidator schemaValidator;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DataEntryResultDto importUser(String jsonContent, String xmlContent) {
        List<String> errors = new ArrayList<>();

        if (jsonContent == null || jsonContent.isBlank()) {
            errors.add("JSON file is empty.");
        }
        if (xmlContent == null || xmlContent.isBlank()) {
            errors.add("XML file is empty.");
        }
        if (!errors.isEmpty()) {
            return DataEntryResultDto.failure(errors);
        }

        schemaValidator.validateJson(jsonContent, JSON_SCHEMA_PATH).forEach(message -> errors.add("JSON: " + message));
        schemaValidator.validateXml(xmlContent, XSD_PATH).forEach(message -> errors.add("XML: " + message));
        if (!errors.isEmpty()) {
            return DataEntryResultDto.failure(errors);
        }

        try {
            User userFromJson = parseJsonUser(jsonContent);
            User userFromXml = parseXmlUser(xmlContent);
            if (!sameUser(userFromJson, userFromXml)) {
                return DataEntryResultDto.failure(List.of(
                        "JSON and XML describe different users. Both files must contain the same user data."
                ));
            }
            return DataEntryResultDto.success(userService.saveNewUser(userFromJson));
        } catch (Exception exception) {
            return DataEntryResultDto.failure(List.of("Failed to save user: " + exception.getMessage()));
        }
    }

    private User parseJsonUser(String jsonContent) throws IOException {
        return objectMapper.readValue(jsonContent, User.class);
    }

    private User parseXmlUser(String xmlContent) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Document document = factory.newDocumentBuilder()
                .parse(new InputSource(new StringReader(xmlContent)));
        document.getDocumentElement().normalize();

        return new User(
                textContent(document, "name"),
                textContent(document, "email"),
                textContent(document, "gender"),
                textContent(document, "status")
        );
    }

    private String textContent(Document document, String tagName) {
        NodeList nodes = document.getElementsByTagName(tagName);
        if (nodes.getLength() == 0 || nodes.item(0) == null) {
            return "";
        }
        return nodes.item(0).getTextContent().trim();
    }

    private boolean sameUser(User first, User second) {
        return first.getName().equals(second.getName())
                && first.getEmail().equals(second.getEmail())
                && first.getGender().equals(second.getGender())
                && first.getStatus().equals(second.getStatus());
    }
}
