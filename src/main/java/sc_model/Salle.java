package sc_model;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(name = "salle")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"id", "nom", "capacite", "disponible"})  // meme ordre que le XSD
public class Salle {
    private int id;
    private String nom;
    private int capacite;
    private boolean disponible;

    public Salle() {}   // obligatoire pour JAXB

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}