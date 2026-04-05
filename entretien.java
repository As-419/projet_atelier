package sn.sene.l2gl.app.model;

public class Entretien {

    private Long vehiculeId;
    private int cout;

    public Entretien(Long vehiculeId, int cout) {
        this.vehiculeId = vehiculeId;
        this.cout = cout;
    }

    public Long getVehiculeId() {
        return vehiculeId;
    }

    public int getCout() {
        return cout;
    }

    @Override
    public String toString() {
        return "Entretien{" +
                "vehiculeId=" + vehiculeId +
                ", cout=" + cout +
                '}';
    }
}