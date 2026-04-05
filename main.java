package sn.tonnom.l2gl.app.app;

import sn.tonnom.l2gl.app.model.*;
import sn.tonnom.l2gl.app.service.ParcAutoService;

public class Main {

    public static void main(String[] args) {

        ParcAutoService service = new ParcAutoService();

        Vehicule v1 = new Vehicule(1L, "AA123", 10000, true, "BON");
        Vehicule v2 = new Vehicule(2L, "BB456", 20000, false, "MOYEN");
        Vehicule v3 = new Vehicule(3L, "CC789", 30000, true, "BON");

        service.ajouterVehicule(v1);
        service.ajouterVehicule(v2);
        service.ajouterVehicule(v3);

        // test entretien
        service.ajouterEntretien(new Entretien(1L, 5000));
        service.ajouterEntretien(new Entretien(1L, 7000));

        System.out.println("Véhicules disponibles : " + service.getVehiculesDisponibles());
        System.out.println("Immatriculations triées : " + service.getImmatriculationsTriees());
        System.out.println("Top 3 km : " + service.top3Kilometrage());
        System.out.println("Moyenne km : " + service.kilometrageMoyen());
        System.out.println("Nombre par état : " + service.nombreParEtat());
        System.out.println("Coût entretien : " + service.coutEntretienParVehicule());
    }
}