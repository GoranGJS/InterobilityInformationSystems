package hr.algebra.iis.users.iisprojectgoran.validation;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;


@Component
public class SchemaValidator {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<String> validateJson(String jsonContent, String schemaClasspath) {
        List<String> errors = new ArrayList<>();
        try (InputStream schemaStream = new ClassPathResource(schemaClasspath).getInputStream()) {
            JsonSchema schema = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7)
                    .getSchema(schemaStream);
            JsonNode jsonNode = objectMapper.readTree(jsonContent);
            schema.validate(jsonNode).forEach(message -> errors.add(message.getMessage()));
        } catch (IOException exception) {
            errors.add("Invalid JSON content.");
        }
        return errors;
    }

    public List<String> validateXml(String xmlContent, String xsdClasspath) {
        List<String> errors = new ArrayList<>();
        try (InputStream xsdStream = new ClassPathResource(xsdClasspath).getInputStream()) {
            SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = schemaFactory.newSchema(new StreamSource(xsdStream));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new StringReader(xmlContent)));
        } catch (SAXException exception) {
            errors.add(exception.getMessage());
        } catch (IOException exception) {
            errors.add("Unable to read or validate XML content.");
        }
        return errors;
    }
}
