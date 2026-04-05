package sn.aida.l2gl.app.model;

import java.util.Objects;

public class Vehicule {

    private Long id;
    private String immatriculation;
    private int kilometrage;
    private boolean disponible;
    private String etat;

    public Vehicule(Long id, String immatriculation, int kilometrage, boolean disponible, String etat) {
        this.id = id;
        this.immatriculation = immatriculation;
        this.kilometrage = kilometrage;
        this.disponible = disponible;
        this.etat = etat;
    }

    public Long getId() { return id; }
    public String getImmatriculation() { return immatriculation; }
    public int getKilometrage() { return kilometrage; }
    public boolean isDisponible() { return disponible; }
    public String getEtat() { return etat; }

    public void setKilometrage(int kilometrage) { this.kilometrage = kilometrage; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    // identité métier = immatriculation
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicule)) return false;
        Vehicule v = (Vehicule) o;
        return immatriculation.equals(v.immatriculation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "id=" + id +
                ", immat='" + immatriculation + '\'' +
                ", km=" + kilometrage +
                ", dispo=" + disponible +
                ", etat='" + etat + '\'' +
                '}';
    }
}