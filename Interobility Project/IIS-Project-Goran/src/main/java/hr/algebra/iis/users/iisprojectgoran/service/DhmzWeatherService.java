package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.dto.DhmzWeatherFeedDto;
import hr.algebra.iis.users.iisprojectgoran.dto.WeatherReadingDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class DhmzWeatherService {

    private static final String CROATIA_WEATHER_URL = "https://vrijeme.hr/hrvatska_n.xml";

    private final RestClient.Builder restClientBuilder;

    public DhmzWeatherFeedDto fetchWeatherFeed() throws IOException {
        String xml = restClientBuilder.build()
                .get()
                .uri(CROATIA_WEATHER_URL)
                .retrieve()
                .body(String.class);

        if (xml == null || xml.isBlank()) {
            throw new IOException("DHMZ weather feed returned an empty response.");
        }

        return parseFeed(xml);
    }

    public List<WeatherReadingDto> filterByCity(List<WeatherReadingDto> readings, String cityQuery) {
        if (cityQuery == null || cityQuery.isBlank()) {
            return readings;
        }

        String normalizedQuery = cityQuery.trim().toLowerCase(Locale.ROOT);
        return readings.stream()
                .filter(reading -> reading.cityName().toLowerCase(Locale.ROOT).contains(normalizedQuery))
                .toList();
    }

    private DhmzWeatherFeedDto parseFeed(String xml) throws IOException {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setExpandEntityReferences(false);

            Document document = factory.newDocumentBuilder()
                    .parse(new InputSource(new StringReader(xml)));
            document.getDocumentElement().normalize();

            String updatedAt = readUpdatedAt(document);
            List<WeatherReadingDto> readings = parseReadings(document);
            return new DhmzWeatherFeedDto(updatedAt, readings, readings.size());
        } catch (Exception exception) {
            throw new IOException("Failed to parse DHMZ weather feed.", exception);
        }
    }

    private String readUpdatedAt(Document document) {
        String date = readFirstText(document, "DatumTermin", "Datum");
        String hour = readFirstText(document, "DatumTermin", "Termin");
        if (date.isBlank() || hour.isBlank()) {
            return "Unknown";
        }
        return date + " " + hour + ":00";
    }

    private List<WeatherReadingDto> parseReadings(Document document) {
        NodeList cityNodes = document.getElementsByTagName("Grad");
        List<WeatherReadingDto> readings = new ArrayList<>();

        for (int index = 0; index < cityNodes.getLength(); index++) {
            Node cityNode = cityNodes.item(index);
            if (cityNode.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }

            Element cityElement = (Element) cityNode;
            Element dataElement = firstChildElement(cityElement, "Podatci");
            if (dataElement == null) {
                continue;
            }

            readings.add(new WeatherReadingDto(
                    textContent(cityElement, "GradIme"),
                    textContent(dataElement, "Temp"),
                    textContent(dataElement, "Vlaga"),
                    textContent(dataElement, "Tlak"),
                    textContent(dataElement, "VjetarSmjer"),
                    textContent(dataElement, "VjetarBrzina"),
                    textContent(dataElement, "Vrijeme")
            ));
        }

        return readings;
    }

    private String readFirstText(Document document, String parentTag, String childTag) {
        NodeList parentNodes = document.getElementsByTagName(parentTag);
        if (parentNodes.getLength() == 0) {
            return "";
        }

        Node parentNode = parentNodes.item(0);
        if (parentNode.getNodeType() != Node.ELEMENT_NODE) {
            return "";
        }

        return textContent((Element) parentNode, childTag);
    }

    private Element firstChildElement(Element parent, String tagName) {
        NodeList children = parent.getElementsByTagName(tagName);
        if (children.getLength() == 0) {
            return null;
        }

        Node child = children.item(0);
        return child.getNodeType() == Node.ELEMENT_NODE ? (Element) child : null;
    }

    private String textContent(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() == 0 || nodes.item(0) == null) {
            return "";
        }
        return nodes.item(0).getTextContent().trim();
    }
}
