package hr.algebra.iis.users.iisprojectgoran.controller;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api")
public class XmlJsonValidationController {

    @PostMapping("/xml-text")
    public ResponseEntity<User> postXmlForUser(@RequestBody String userString) {
        try {
            initValidator("C:\\xsd\\user.xsd");
            isValid(userString, "C:\\xsd\\user.xsd");
        } catch (SAXException | IOException e) {
            throw new RuntimeException(e);
        }
        User user = new User();
        return ResponseEntity.ok(user);
    }

    private Validator initValidator(String xsdPath) throws SAXException {
        SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Source schemaFile = new StreamSource(getFile(xsdPath));
        Schema schema = factory.newSchema(schemaFile);
        return schema.newValidator();
    }

    private File getFile(String location) {
        return new File(getClass().getClassLoader().getResource(location).getFile());
    }

    public boolean isValid(String xmlContent, String xsdPath) throws IOException, SAXException {
        Validator validator = initValidator(xsdPath);
        try {
            validator.validate(new StreamSource(xmlContent));
            return true;
        } catch (SAXException e) {
            return false;
        }
    }
}
