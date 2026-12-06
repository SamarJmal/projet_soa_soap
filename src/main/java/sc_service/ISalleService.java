package sc_service;


import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import sc_model.Salle;

import java.util.List;

@WebService(name = "ISalleService", targetNamespace = "http://service.smartcampus.com/")
public interface ISalleService {

    @WebMethod(operationName = "getSalles")
    List<Salle> getSalles();

    @WebMethod(operationName = "ajouterSalle")
    boolean ajouterSalle(@WebParam(name = "nom") String nom,
                         @WebParam(name = "capacite") int capacite);

    @WebMethod(operationName = "supprimerSalle")
    boolean supprimerSalle(@WebParam(name = "id") int id);

    @WebMethod(operationName = "changerEtat")
    boolean changerEtat(@WebParam(name = "id") int id);

    @WebMethod(operationName = "exporterSallesXML")
    String exporterSallesXML();

    @WebMethod(operationName = "compterSallesLibres")
    int compterSallesLibres();

    @WebMethod(operationName = "getNomsSallesLibres")
    List<String> getNomsSallesLibres();
}