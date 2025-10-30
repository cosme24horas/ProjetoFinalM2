package util;

import model.Cartao;
import model.Gol;
import model.Jogo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CsvReader {
    
    /**
     * Faz o parse de uma linha CSV, tratando campos entre aspas
     */
    private static String[] parseCsvLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(currentField.toString().trim());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        result.add(currentField.toString().trim());
        
        return result.toArray(new String[0]);
    }
    
    /**
     * Lê os jogos do arquivo CSV usando Streams
     * Utiliza Files.lines() para leitura, skip() para pular cabeçalho,
     * map() para transformação e collect() para coletar resultados
     * 
     * Estrutura do CSV:
     * [0]ID, [1]rodata, [2]data, [3]hora, [4]mandante, [5]visitante,
     * [6]formacao_mandante, [7]formacao_visitante, [8]tecnico_mandante, [9]tecnico_visitante,
     * [10]vencedor, [11]arena, [12]mandante_Placar, [13]visitante_Placar,
     * [14]mandante_Estado, [15]visitante_Estado
     */
    public static List<Jogo> lerJogos(String path) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(path))) {
            return lines
                    .skip(1) // Pula o cabeçalho
                    .map(line -> {
                        try {
                            String[] campos = parseCsvLine(line);
                            if (campos.length >= 16) {
                                Jogo jogo = new Jogo();
                                jogo.setId(Integer.parseInt(campos[0]));
                                jogo.setData(campos[2]);
                                jogo.setMandante(campos[4]);
                                jogo.setVisitante(campos[5]);
                                jogo.setMandantePlacar(Integer.parseInt(campos[12]));
                                jogo.setVisitantePlacar(Integer.parseInt(campos[13]));
                                jogo.setEstadoMandante(campos[14]);
                                jogo.setEstadoVisitante(campos[15]);
                                return jogo;
                            }
                        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                            System.err.println("Linha ignorada no arquivo de jogos: " + line);
                            System.err.println("Erro: " + e.getMessage());
                        }
                        return null;
                    })
                    .filter(jogo -> jogo != null) // Remove entradas nulas
                    .collect(Collectors.toList()); // Coleta em uma lista
        }
    }

    /**
     * Lê os gols do arquivo CSV usando Streams
     * Utiliza Files.lines(), skip(), map(), filter() e collect()
     * 
     * Estrutura do CSV:
     * [0]partida_id, [1]rodata, [2]clube, [3]atleta, [4]minuto, [5]tipo_de_gol
     * 
     * Nota: O campo minuto pode ter formatos como "45", "45+1", "90+2"
     */
    public static List<Gol> lerGols(String path) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(path))) {
            return lines
                    .skip(1) // Pula o cabeçalho
                    .map(line -> {
                        try {
                            String[] campos = parseCsvLine(line);
                            if (campos.length >= 6) {
                                Gol gol = new Gol();
                                gol.setJogoId(Integer.parseInt(campos[0]));
                                gol.setClube(campos[2]);
                                gol.setJogador(campos[3]);
                                
                                // Extrai apenas o número do minuto (remove "+X" se existir)
                                String minutoStr = campos[4];
                                if (minutoStr.contains("+")) {
                                    minutoStr = minutoStr.substring(0, minutoStr.indexOf('+'));
                                }
                                gol.setMinuto(Integer.parseInt(minutoStr));
                                
                                // Tipo de gol pode ser vazio (""), "penalti", "Penalty" ou "contra"
                                // Aceita variações: penalti, pênalti, penalty, Penalty
                                String tipoGol = campos[5].trim().toLowerCase();
                                gol.setPenalti(tipoGol.contains("penal"));
                                gol.setContra(tipoGol.contains("contra"));
                                return gol;
                            }
                        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                            System.err.println("Linha ignorada no arquivo de gols: " + line);
                            System.err.println("Erro: " + e.getMessage());
                        }
                        return null;
                    })
                    .filter(gol -> gol != null) // Filtra entradas válidas
                    .collect(Collectors.toList()); // Coleta os resultados
        }
    }

    /**
     * Lê os cartões do arquivo CSV usando Streams
     * Utiliza Files.lines(), skip(), map(), filter() e collect()
     * 
     * Estrutura do CSV (8 campos):
     * [0]partida_id, [1]rodata, [2]clube, [3]cartao, [4]atleta,
     * [5]num_camisa, [6]posicao, [7]minuto
     * 
     * IMPORTANTE: cartao está em [3] e atleta em [4] (ordem invertida!)
     */
    public static List<Cartao> lerCartoes(String path) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(path))) {
            return lines
                    .skip(1) // Pula o cabeçalho
                    .map(line -> {
                        try {
                            String[] campos = parseCsvLine(line);
                            if (campos.length >= 5) {
                                Cartao cartao = new Cartao();
                                cartao.setJogoId(Integer.parseInt(campos[0]));
                                cartao.setClube(campos[2]);
                                cartao.setCartao(campos[3].trim()); // cartao está em [3]!
                                cartao.setJogador(campos[4].trim()); // atleta está em [4]!
                                return cartao;
                            }
                        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                            System.err.println("Linha ignorada no arquivo de cartões: " + line);
                            System.err.println("Erro: " + e.getMessage());
                        }
                        return null;
                    })
                    .filter(cartao -> cartao != null) // Filtra entradas válidas
                    .collect(Collectors.toList()); // Coleta os resultados em uma lista
        }
    }
}
