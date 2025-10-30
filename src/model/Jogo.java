package model;

public class Jogo {
    private int id;
    private String data;
    private String mandante;
    private String visitante;
    private int mandantePlacar;
    private int visitantePlacar;
    private String estadoVisitante;
    private String estadoMandante;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }
    public String getMandante() {
        return mandante;
    }
    public void setMandante(String mandante) {
        this.mandante = mandante;
    }
    public String getVisitante() {
        return visitante;
    }
    public void setVisitante(String visitante) {
        this.visitante = visitante;
    }
    public int getMandantePlacar() {
        return mandantePlacar;
    }
    public void setMandantePlacar(int mandantePlacar) {
        this.mandantePlacar = mandantePlacar;
    }
    public int getVisitantePlacar() {
        return visitantePlacar;
    }
    public void setVisitantePlacar(int visitantePlacar) {
        this.visitantePlacar = visitantePlacar;
    }
    public String getEstadoVisitante() {
        return estadoVisitante;
    }
    public void setEstadoVisitante(String estadoVisitante) {
        this.estadoVisitante = estadoVisitante;
    }
    public String getEstadoMandante() {
        return estadoMandante;
    }
    public void setEstadoMandante(String estadoMandante) {
        this.estadoMandante = estadoMandante;
    }
}
