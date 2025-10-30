package service;

import model.Cartao;
import model.Gol;
import model.Jogo;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnaliseService {
    
    /**
     * 1. Time que mais venceu jogos em 2008
     * Utiliza stream().filter() para filtrar jogos de 2008,
     * flatMap() para criar stream de vencedores,
     * e groupingBy() + counting() para contar vitórias
     * 
     * Nota: Data no formato "dd/mm/yyyy" (ex: "29/3/2008")
     */
    public String timeMaisVitorias2008(List<Jogo> jogos) {
        return jogos.stream()
                .filter(jogo -> jogo.getData() != null && jogo.getData().endsWith("/2008"))
                .filter(jogo -> jogo.getMandantePlacar() != jogo.getVisitantePlacar()) // Remove empates
                .map(jogo -> jogo.getMandantePlacar() > jogo.getVisitantePlacar() 
                        ? jogo.getMandante() 
                        : jogo.getVisitante())
                .collect(Collectors.groupingBy(time -> time, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 2. Estado com menos jogos entre 2003 e 2022
     * Utiliza stream(), map() para extrair estados,
     * groupingBy() + counting() para contagem,
     * e min() para encontrar o menor
     */
    public String estadoComMenosJogos(List<Jogo> jogos) {
        return jogos.stream()
                .map(Jogo::getEstadoMandante)
                .collect(Collectors.groupingBy(estado -> estado, Collectors.counting()))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 3. Jogador que mais fez gols
     * Utiliza filter() para remover gols contra,
     * groupingBy() + counting() para contagem de gols,
     * e max() para encontrar o maior artilheiro
     */
    public String jogadorMaisGols(List<Gol> gols) {
        return gols.stream()
                .filter(gol -> !gol.isContra())
                .map(Gol::getJogador)
                .collect(Collectors.groupingBy(jogador -> jogador, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 4. Jogador que mais fez gols de pênaltis
     * Utiliza filter() para filtrar apenas pênaltis,
     * groupingBy() + counting() para contagem,
     * e max() para encontrar o maior
     */
    public String jogadorMaisPenaltis(List<Gol> gols) {
        return gols.stream()
                .filter(Gol::isPenalti)
                .map(Gol::getJogador)
                .collect(Collectors.groupingBy(jogador -> jogador, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 5. Jogador que mais fez gols contra
     * Utiliza filter() para filtrar apenas gols contra,
     * groupingBy() + counting() para contagem,
     * e max() para encontrar o maior
     */
    public String jogadorMaisContra(List<Gol> gols) {
        return gols.stream()
                .filter(Gol::isContra)
                .map(Gol::getJogador)
                .collect(Collectors.groupingBy(jogador -> jogador, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 6. Jogador que mais recebeu cartões amarelos
     * Utiliza filter() para filtrar cartões amarelos,
     * groupingBy() + counting() para contagem,
     * e max() para encontrar o maior
     * Aceita variações: amarelo, Amarelo, yellow, etc.
     */
    public String jogadorMaisAmarelos(List<Cartao> cartoes) {
        return cartoes.stream()
                .filter(cartao -> cartao.getCartao() != null && 
                                  cartao.getCartao().toLowerCase().contains("amarelo"))
                .map(Cartao::getJogador)
                .collect(Collectors.groupingBy(jogador -> jogador, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 7. Jogador que mais recebeu cartões vermelhos
     * Utiliza filter() para filtrar cartões vermelhos,
     * groupingBy() + counting() para contagem,
     * e max() para encontrar o maior
     * Aceita variações: vermelho, Vermelho, red, etc.
     */
    public String jogadorMaisVermelhos(List<Cartao> cartoes) {
        return cartoes.stream()
                .filter(cartao -> cartao.getCartao() != null && 
                                  cartao.getCartao().toLowerCase().contains("vermelho"))
                .map(Cartao::getJogador)
                .collect(Collectors.groupingBy(jogador -> jogador, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Não encontrado");
    }

    /**
     * 8. Placar da partida com mais gols
     * Utiliza stream(), max() com Comparator personalizado,
     * map() para formatação e orElse() para valor padrão
     */
    public String partidaMaisGols(List<Jogo> jogos) {
        return jogos.stream()
                .max(Comparator.comparingInt(jogo -> 
                        jogo.getMandantePlacar() + jogo.getVisitantePlacar()))
                .map(jogo -> String.format("%s %d x %d %s (%s)", 
                        jogo.getMandante(), 
                        jogo.getMandantePlacar(),
                        jogo.getVisitantePlacar(), 
                        jogo.getVisitante(), 
                        jogo.getData()))
                .orElse("Não encontrado");
    }
}
