package controller;

import model.Cartao;
import model.Gol;
import model.Jogo;
import service.AnaliseService;
import util.CsvReader;
import view.CampeonatoView;

import java.util.List;

public class CampeonatoController {
    private AnaliseService service;
    private CampeonatoView view;
    
    public CampeonatoController() {
        this.service = new AnaliseService();
        this.view = new CampeonatoView();
    }
    
    public void executarAnalise() {
        try {
            // Carregar dados dos CSVs
            List<Jogo> jogos = CsvReader.lerJogos("campeonato-brasileiro-full.csv");
            List<Gol> gols = CsvReader.lerGols("campeonato-brasileiro-gols.csv");
            List<Cartao> cartoes = CsvReader.lerCartoes("campeonato-brasileiro-cartoes.csv");
            
            // Exibir cabeçalho
            view.exibirCabecalho();
            
            // Executar análises e exibir resultados
            String timeMaisVitorias = service.timeMaisVitorias2008(jogos);
            view.exibirTimeMaisVitorias2008(timeMaisVitorias);
            
            String estadoMenosJogos = service.estadoComMenosJogos(jogos);
            view.exibirEstadoMenosJogos(estadoMenosJogos);
            
            String jogadorMaisGols = service.jogadorMaisGols(gols);
            view.exibirJogadorMaisGols(jogadorMaisGols);
            
            String jogadorMaisPenaltis = service.jogadorMaisPenaltis(gols);
            view.exibirJogadorMaisPenaltis(jogadorMaisPenaltis);
            
            String jogadorMaisContra = service.jogadorMaisContra(gols);
            view.exibirJogadorMaisGolsContra(jogadorMaisContra);
            
            String jogadorMaisAmarelos = service.jogadorMaisAmarelos(cartoes);
            view.exibirJogadorMaisCartoesAmarelos(jogadorMaisAmarelos);
            
            String jogadorMaisVermelhos = service.jogadorMaisVermelhos(cartoes);
            view.exibirJogadorMaisCartoesVermelhos(jogadorMaisVermelhos);
            
            String partidaMaisGols = service.partidaMaisGols(jogos);
            view.exibirPartidaMaisGols(partidaMaisGols);
            
            // Exibir rodapé
            view.exibirRodape();
            
        } catch (Exception e) {
            view.exibirErro("Erro ao processar os dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
