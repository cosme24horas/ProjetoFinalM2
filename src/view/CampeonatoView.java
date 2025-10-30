package view;

public class CampeonatoView {
    
    public void exibirCabecalho() {
        System.out.println("=".repeat(80));
        System.out.println("ANÁLISE DO CAMPEONATO BRASILEIRO (2003-2022)");
        System.out.println("=".repeat(80));
        System.out.println();
    }
    
    public void exibirTimeMaisVitorias2008(String time) {
        System.out.println("1. Time que mais venceu jogos em 2008:");
        System.out.println("   → " + time);
        System.out.println();
    }
    
    public void exibirEstadoMenosJogos(String estado) {
        System.out.println("2. Estado com menos jogos entre 2003 e 2022:");
        System.out.println("   → " + estado);
        System.out.println();
    }
    
    public void exibirJogadorMaisGols(String jogador) {
        System.out.println("3. Jogador que mais fez gols:");
        System.out.println("   → " + jogador);
        System.out.println();
    }
    
    public void exibirJogadorMaisPenaltis(String jogador) {
        System.out.println("4. Jogador que mais fez gols de pênaltis:");
        System.out.println("   → " + jogador);
        System.out.println();
    }
    
    public void exibirJogadorMaisGolsContra(String jogador) {
        System.out.println("5. Jogador que mais fez gols contra:");
        System.out.println("   → " + jogador);
        System.out.println();
    }
    
    public void exibirJogadorMaisCartoesAmarelos(String jogador) {
        System.out.println("6. Jogador que mais recebeu cartões amarelos:");
        System.out.println("   → " + jogador);
        System.out.println();
    }
    
    public void exibirJogadorMaisCartoesVermelhos(String jogador) {
        System.out.println("7. Jogador que mais recebeu cartões vermelhos:");
        System.out.println("   → " + jogador);
        System.out.println();
    }
    
    public void exibirPartidaMaisGols(String partida) {
        System.out.println("8. Placar da partida com mais gols:");
        System.out.println("   → " + partida);
        System.out.println();
    }
    
    public void exibirRodape() {
        System.out.println("=".repeat(80));
        System.out.println("Análise concluída com sucesso!");
        System.out.println("=".repeat(80));
    }
    
    public void exibirErro(String mensagem) {
        System.err.println("ERRO: " + mensagem);
    }
}
