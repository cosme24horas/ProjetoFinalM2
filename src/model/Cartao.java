package model;

public class Cartao {
    private int jogoId;
    private String jogador;
    private String clube;
    private String cartao; // "amarelo" ou "vermelho"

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
    public String getCartao() {
        return cartao;
    }
    public void setCartao(String cartao) {
        this.cartao = cartao;
    }
}
