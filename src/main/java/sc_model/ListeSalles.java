package sc_model;

import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "salles")
@XmlAccessorType(XmlAccessType.FIELD)
public class ListeSalles {

    @XmlElement(name = "salle")
    private List<Salle> salles = new ArrayList<>();

    public List<Salle> getSalles() { return salles; }
    public void setSalles(List<Salle> salles) { this.salles = salles; }
}