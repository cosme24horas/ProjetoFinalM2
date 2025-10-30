package model;

public class Gol {
    private int jogoId;
    private String jogador;
    private String clube;
    private int minuto;
    private boolean penalti;
    private boolean contra;

    public int getJogoId() {
        return jogoId;
    }   

    public void setJogoId(int jogoId) {
        this.jogoId = jogoId;
    }

    public String getJogador() {
        return jogador;
    }

    public void setJogador(String jogador) {
        this.jogador = jogador;
    }

    public String getClube() {
        return clube;
    }

    public void setClube(String clube) {
        this.clube = clube;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public boolean isPenalti() {
        return penalti;
    }

    public void setPenalti(boolean penalti) {
        this.penalti = penalti;
    }

    public boolean isContra() {
        return contra;
    }

    public void setContra(boolean contra) {
        this.contra = contra;
    }
}
