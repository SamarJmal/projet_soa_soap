package sc_service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import sc_model.Salle;
import sc_model.ListeSalles;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

public class XmlUtil {

    public static String sallesVersXml(List<Salle> salles) throws Exception {
        ListeSalles wrapper = new ListeSalles();
        wrapper.setSalles(salles);

        JAXBContext ctx = JAXBContext.newInstance(ListeSalles.class);
        Marshaller m = ctx.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Schema schema = sf.newSchema(XmlUtil.class.getResource("/salles.xsd"));
        m.setSchema(schema);

        StringWriter sw = new StringWriter();
        m.marshal(wrapper, sw);
        return sw.toString();
    }

    private static Document lire(String xml) throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new InputSource(new StringReader(xml)));
    }

    public static int compterSallesLibres(String xml) throws Exception {
        XPath xpath = XPathFactory.newInstance().newXPath();
        Double n = (Double) xpath.evaluate(
                "count(//salle[disponible='true'])", lire(xml), XPathConstants.NUMBER);
        return n.intValue();
    }

    public static List<String> nomsSallesLibres(String xml) throws Exception {
        XPath xpath = XPathFactory.newInstance().newXPath();
        NodeList nodes = (NodeList) xpath.evaluate(
                "//salle[disponible='true']/nom", lire(xml), XPathConstants.NODESET);
        List<String> noms = new ArrayList<>();
        for (int i = 0; i < nodes.getLength(); i++) {
            noms.add(nodes.item(i).getTextContent());
        }
        return noms;
    }
}
