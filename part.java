package sn.aida.l2gl.app.service;

import sn.tonnom.l2gl.app.model.*;

import java.util.*;
import java.util.stream.Collectors;

public class ParcAutoService {

    private List<Vehicule> vehicules = new ArrayList<>();
    private Map<String, Vehicule> indexParImmat = new HashMap<>();
    private Map<Long, List<Entretien>> entretiensParVehiculeId = new HashMap<>();

    // Étape 6
    public void ajouterVehicule(Vehicule v) {
        if (v == null || indexParImmat.containsKey(v.getImmatriculation())) {
            return;
        }
        vehicules.add(v);
        indexParImmat.put(v.getImmatriculation(), v);
    }

    public void supprimerVehicule(String immat) {
        Vehicule v = indexParImmat.remove(immat);
        if (v != null) {
            vehicules.remove(v);
        }
    }

    public Vehicule rechercher(String immat) {
        return indexParImmat.get(immat);
    }

    // Étape 7
    public Set<Vehicule> vehiculesUniques() {
        return new HashSet<>(vehicules);
    }

    // Étape 8
    public void ajouterEntretien(Entretien e) {
        entretiensParVehiculeId
                .computeIfAbsent(e.getVehiculeId(), k -> new ArrayList<>())
                .add(e);
    }

    public List<Entretien> getEntretiens(Long vehiculeId) {
        return entretiensParVehiculeId.getOrDefault(vehiculeId, new ArrayList<>());
    }

    // Étape 9
    public List<Vehicule> getVehiculesDisponibles() {
        return vehicules.stream()
                .filter(Vehicule::isDisponible)
                .toList();
    }

    public List<String> getImmatriculationsTriees() {
        return vehicules.stream()
                .map(Vehicule::getImmatriculation)
                .sorted()
                .toList();
    }

    public List<Vehicule> top3Kilometrage() {
        return vehicules.stream()
                .sorted(Comparator.comparing(Vehicule::getKilometrage).reversed())
                .limit(3)
                .toList();
    }

    // Étape 10
    public double kilometrageMoyen() {
        return vehicules.stream()
                .mapToInt(Vehicule::getKilometrage)
                .average()
                .orElse(0);
    }

    public Map<String, Long> nombreParEtat() {
        return vehicules.stream()
                .collect(Collectors.groupingBy(
                        Vehicule::getEtat,
                        Collectors.counting()
                ));
    }

    public Map<Long, Integer> coutEntretienParVehicule() {
        return entretiensParVehiculeId.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().stream()
                                .mapToInt(Entretien::getCout)
                                .sum()
                ));
    }
}