package sc_serveur;


import jakarta.xml.ws.Endpoint;
import sc_service.SalleService;

public class ServeurSOAP {
    public static void main(String[] args) {
        String url = "http://localhost:8081/smartcampus/soap";
        Endpoint.publish(url, new SalleService());
        System.out.println("Service SOAP publie : " + url);
        System.out.println("WSDL : " + url + "?wsdl");
    }
}