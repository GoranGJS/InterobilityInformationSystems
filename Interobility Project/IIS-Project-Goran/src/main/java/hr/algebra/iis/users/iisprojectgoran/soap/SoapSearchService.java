package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.service.CloudUserService;
import hr.algebra.iis.users.iisprojectgoran.validation.SchemaValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class SoapSearchService {


    private static final String USERS_XSD_PATH = "xsd/users.xsd";

    private final CloudUserService cloudUserService;
    private final SchemaValidator schemaValidator;

    public List<User> search(String term) throws IOException {

        List<User> sourceUsers = cloudUserService.getAllUsers();

        // Convert gorest json to XML and validate against users.xsd.
        String generatedXml = buildUsersXml(sourceUsers);
        List<String> validationErrors = schemaValidator.validateXml(generatedXml, USERS_XSD_PATH);
        if (!validationErrors.isEmpty()) {
            throw new IllegalArgumentException(String.join("; ", validationErrors));
        }

        //Return all or filter XPath.
        String normalizedTerm = term == null ? "" : term.trim().toLowerCase(Locale.ROOT);
        return normalizedTerm.isBlank()
                ? sourceUsers
                : filterByXPath(generatedXml, normalizedTerm);
    }


    // Builds a <users> document from the REST response.
    private String buildUsersXml(List<User> users) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<users>\n");
        for (User user : users) {
            xml.append("  <user>\n")
                    .append(tag("name", user.getName(), "    "))
                    .append(tag("email", user.getEmail(), "    "))
                    .append(tag("gender", user.getGender(), "    "))
                    .append(tag("status", user.getStatus(), "    "))
                    .append("  </user>\n");
        }
        xml.append("</users>\n");
        return xml.toString();
    }

    // Format single XML element line
    private String tag(String name, String value, String indent) {
        return indent + "<" + name + ">" + (value == null ? "" : value) + "</" + name + ">\n";
    }


    // Case-insensitive match on name/email (contains) and gender/status (exact)
    private List<User> filterByXPath(String xmlContent, String normalizedTerm) {
        try {
            Document document = parseDocument(xmlContent);
            String safeTerm = normalizedTerm.replace("'", "");
            String expression = "/users/user[" +
                    "contains(translate(name,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + safeTerm + "') or " +
                    "contains(translate(email,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + safeTerm + "') or " +
                    "translate(gender,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" + safeTerm + "' or " +
                    "translate(status,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" + safeTerm + "'" +
                    "]";

            XPath xpath = XPathFactory.newInstance().newXPath();
            NodeList nodes = (NodeList) xpath.evaluate(expression, document, XPathConstants.NODESET);

            List<User> users = new ArrayList<>();
            for (int index = 0; index < nodes.getLength(); index++) {
                Node node = nodes.item(index);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    users.add(toUser((Element) node));
                }
            }
            return users;
        } catch (Exception exception) {
            return List.of();
        }
    }

    // Parses XML string into DOM for XPath
    private Document parseDocument(String xmlContent) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Document document = factory.newDocumentBuilder()
                .parse(new InputSource(new StringReader(xmlContent)));
        document.getDocumentElement().normalize();
        return document;
    }


    private User toUser(Element userElement) {
        return new User(
                textContent(userElement, "name"),
                textContent(userElement, "email"),
                textContent(userElement, "gender"),
                textContent(userElement, "status")
        );
    }

    // Reads trimmed text from first child element with given tag name
    private String textContent(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() == 0 || nodes.item(0) == null) {
            return "";
        }
        return nodes.item(0).getTextContent().trim();
    }
}
