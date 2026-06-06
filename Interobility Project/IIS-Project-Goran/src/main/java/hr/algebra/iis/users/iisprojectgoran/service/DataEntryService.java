package hr.algebra.iis.users.iisprojectgoran.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import hr.algebra.iis.users.iisprojectgoran.dto.DataEntryResultDto;
import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class DataEntryService {

    private static final String JSON_SCHEMA_PATH = "schema/user.schema.json";
    private static final String XSD_PATH = "xsd/user.xsd";

    private final UserService userService;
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

        errors.addAll(validateJson(jsonContent));
        errors.addAll(validateXml(xmlContent));
        if (!errors.isEmpty()) {
            return DataEntryResultDto.failure(errors);
        }

        try {
            UserDto userFromJson = parseJsonUser(jsonContent);
            UserDto userFromXml = parseXmlUser(xmlContent);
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

    private List<String> validateJson(String jsonContent) {
        List<String> errors = new ArrayList<>();
        try (InputStream schemaStream = new ClassPathResource(JSON_SCHEMA_PATH).getInputStream()) {
            JsonSchema schema = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7)
                    .getSchema(schemaStream);
            JsonNode jsonNode = objectMapper.readTree(jsonContent);
            Set<ValidationMessage> validationMessages = schema.validate(jsonNode);
            validationMessages.forEach(message -> errors.add("JSON: " + message.getMessage()));
        } catch (IOException exception) {
            errors.add("JSON: invalid file content.");
        }
        return errors;
    }

    private List<String> validateXml(String xmlContent) {
        List<String> errors = new ArrayList<>();
        try (InputStream xsdStream = new ClassPathResource(XSD_PATH).getInputStream()) {
            SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = schemaFactory.newSchema(new StreamSource(xsdStream));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new StringReader(xmlContent)));
        } catch (SAXException exception) {
            errors.add("XML: " + exception.getMessage());
        } catch (IOException exception) {
            errors.add("XML: invalid file content.");
        }
        return errors;
    }

    private UserDto parseJsonUser(String jsonContent) throws IOException {
        return objectMapper.readValue(jsonContent, UserDto.class);
    }

    private UserDto parseXmlUser(String xmlContent) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Document document = factory.newDocumentBuilder()
                .parse(new InputSource(new StringReader(xmlContent)));
        document.getDocumentElement().normalize();

        return new UserDto(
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

    private boolean sameUser(UserDto first, UserDto second) {
        return first.name().equals(second.name())
                && first.email().equals(second.email())
                && first.gender().equals(second.gender())
                && first.status().equals(second.status());
    }
}
