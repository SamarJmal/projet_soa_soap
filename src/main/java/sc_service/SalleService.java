package sc_service;

import jakarta.jws.WebService;
import sc_dao.SalleDAO;
import sc_model.Salle;

import java.util.ArrayList;
import java.util.List;

@WebService(
        endpointInterface = "sc_service.ISalleService",
        serviceName = "SalleWebService",
        portName = "SallePort",
        targetNamespace = "http://service.smartcampus.com/"
)
public class SalleService implements ISalleService {

    private final SalleDAO dao = new SalleDAO();

    @Override
    public List<Salle> getSalles() {
        return dao.getAll();
    }

    @Override
    public boolean ajouterSalle(String nom, int capacite) {
        if (nom == null || nom.trim().isEmpty() || capacite < 1 || capacite > 1000) {
            return false;
        }
        return dao.ajouter(nom.trim(), capacite);
    }

    @Override
    public boolean supprimerSalle(int id) {
        return dao.supprimer(id);
    }

    @Override
    public boolean changerEtat(int id) {
        return dao.changerEtat(id);
    }

    @Override
    public String exporterSallesXML() {
        try {
            return XmlUtil.sallesVersXml(dao.getAll());
        } catch (Exception e) {
            return "XML invalide : " + e.getMessage();
        }
    }

    @Override
    public int compterSallesLibres() {
        try {
            return XmlUtil.compterSallesLibres(XmlUtil.sallesVersXml(dao.getAll()));
        } catch (Exception e) {
            return -1;
        }
    }

    @Override
    public List<String> getNomsSallesLibres() {
        try {
            return XmlUtil.nomsSallesLibres(XmlUtil.sallesVersXml(dao.getAll()));
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}