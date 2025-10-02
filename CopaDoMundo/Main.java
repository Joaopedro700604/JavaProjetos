package CopaDoMundo;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CampeonatoService campeonatoService = new CampeonatoService();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=================================");
            System.out.println("    CAMPEONATO DE FUTEBOL");
            System.out.println("=================================");
            System.out.println("1. Listar Todos os Times");
            System.out.println("2. Listar Grupos e Classificacao");
            System.out.println("3. Listar Partidas da Fase de Grupos");
            System.out.println("4. Simular Partida Especifica");
            System.out.println("5. Simular Todas as Partidas dos Grupos");
            System.out.println("6. Mostrar Classificados para Oitavas");
            System.out.println("7. Simular Oitavas de Final");
            System.out.println("8. Simular Quartas de Final");
            System.out.println("9. Simular Semifinal");
            System.out.println("10. Simular Final");
            System.out.println("11. Simular Campeonato Completo");
            System.out.println("12. Mostrar Artilharia");
            System.out.println("13. Mostrar Campeao");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.println("\n--- TODOS OS TIMES ---");
                    List<Time> times = campeonatoService.listarTimes();
                    for (int i = 0; i < times.size(); i++) {
                        System.out.println((i + 1) + ". " + times.get(i).getInfoResumida());
                    }
                }

                case 2 -> {
                    System.out.println("\n--- GRUPOS E CLASSIFICACAO ---");
                    List<Grupo> grupos = campeonatoService.listarGrupos();
                    for (Grupo grupo : grupos) {
                        System.out.println("\nGRUPO " + grupo.getNome() + ":");
                        List<Time> classificacao = grupo.getClassificacao();
                        for (int i = 0; i < classificacao.size(); i++) {
                            Time time = classificacao.get(i);
                            System.out.printf("%d. %s | Pts: %d | J: %d | SG: %d\n",
                                    i + 1, time.getNome(), time.getPontos(), time.getJogos(), time.getSaldoGols());
                        }
                    }
                }

                case 3 -> {
                    System.out.println("\n--- PARTIDAS DA FASE DE GRUPOS ---");
                    List<Grupo> grupos = campeonatoService.listarGrupos();
                    for (Grupo grupo : grupos) {
                        System.out.println("\nGRUPO " + grupo.getNome() + ":");
                        List<Partida> partidas = grupo.getPartidas();
                        for (Partida partida : partidas) {
                            System.out.println("  " + partida);
                        }
                    }
                }

                case 4 -> {
                    System.out.println("\n--- SIMULAR PARTIDA ESPECIFICA ---");
                    System.out.print("Digite o ID da partida: ");
                    String idPartida = scanner.nextLine();

                    // Buscar a partida em todos os grupos
                    boolean encontrada = false;
                    for (Grupo grupo : campeonatoService.listarGrupos()) {
                        for (Partida partida : grupo.getPartidas()) {
                            if (partida.getId().equals(idPartida)) {
                                campeonatoService.simularPartida(partida);
                                System.out.println("Partida simulada: " + partida);
                                encontrada = true;
                                break;
                            }
                        }
                        if (encontrada) break;
                    }

                    if (!encontrada) {
                        System.out.println("Partida nao encontrada!");
                    }
                }

                case 5 -> {
                    System.out.println("\n--- SIMULAR TODAS AS PARTIDAS DOS GRUPOS ---");
                    campeonatoService.simularTodasPartidasGrupos();
                    System.out.println("Todas as partidas da fase de grupos foram simuladas!");
                }

                case 6 -> {
                    System.out.println("\n--- CLASSIFICADOS PARA OITAVAS ---");
                    List<Time> classificados = campeonatoService.getClassificadosFaseGrupos();
                    if (classificados.isEmpty()) {
                        System.out.println("Nenhum time classificado ainda!");
                    } else {
                        System.out.println("Times classificados para as oitavas:");
                        for (int i = 0; i < classificados.size(); i++) {
                            Time time = classificados.get(i);
                            System.out.println((i + 1) + ". " + time.getNome() + " | Pts: " + time.getPontos() + " | SG: " + time.getSaldoGols());
                        }
                    }
                }

                case 7 -> {
                    System.out.println("\n--- SIMULAR OITAVAS DE FINAL ---");
                    campeonatoService.avancarParaOitavas();
                    for (Partida partida : campeonatoService.getOitavas().getPartidas()) {
                        campeonatoService.simularPartida(partida);
                        System.out.println(partida);
                    }
                    System.out.println("\nVencedores das Oitavas:");
                    for (Time time : campeonatoService.getOitavas().getVencedores()) {
                        System.out.println("- " + time.getNome());
                    }
                }

                case 8 -> {
                    System.out.println("\n--- SIMULAR QUARTAS DE FINAL ---");
                    campeonatoService.avancarParaQuartas();
                    for (Partida partida : campeonatoService.getQuartas().getPartidas()) {
                        campeonatoService.simularPartida(partida);
                        System.out.println(partida);
                    }
                    System.out.println("\nVencedores das Quartas:");
                    for (Time time : campeonatoService.getQuartas().getVencedores()) {
                        System.out.println("- " + time.getNome());
                    }
                }

                case 9 -> {
                    System.out.println("\n--- SIMULAR SEMIFINAL ---");
                    campeonatoService.avancarParaSemi();
                    for (Partida partida : campeonatoService.getSemi().getPartidas()) {
                        campeonatoService.simularPartida(partida);
                        System.out.println(partida);
                    }
                    System.out.println("\nFinalistas:");
                    for (Time time : campeonatoService.getSemi().getVencedores()) {
                        System.out.println("- " + time.getNome());
                    }
                }

                case 10 -> {
                    System.out.println("\n--- SIMULAR FINAL ---");
                    campeonatoService.avancarParaFinal();
                    if (campeonatoService.getFinalPartida() != null) {
                        campeonatoService.simularFinal();
                        System.out.println(campeonatoService.getFinalPartida());
                        if (campeonatoService.getCampeao() != null) {
                            System.out.println("\n*** CAMPEAO: " + campeonatoService.getCampeao().getNome() + " ***");
                        }
                    } else {
                        System.out.println("Final ainda nao pode ser disputada!");
                    }
                }

                case 11 -> {
                    System.out.println("\n--- SIMULAR CAMPEONATO COMPLETO ---");
                    campeonatoService.simularCampeonatoCompleto();
                    System.out.println("Campeonato simulado com sucesso!");

                    if (campeonatoService.getCampeao() != null) {
                        System.out.println("\n*** CAMPEAO: " + campeonatoService.getCampeao().getNome() + " ***");
                    }
                }

                case 12 -> {
                    System.out.println("\n--- ARTILHARIA ---");
                    List<Time> artilharia = campeonatoService.getArtilharia();
                    for (int i = 0; i < artilharia.size(); i++) {
                        Time time = artilharia.get(i);
                        System.out.println((i + 1) + ". " + time.getNome() + " | Gols: " + time.getGolsMarcados());
                    }
                }

                case 13 -> {
                    System.out.println("\n--- CAMPEAO ---");
                    if (campeonatoService.getCampeao() != null) {
                        Time campeao = campeonatoService.getCampeao();
                        System.out.println("*** CAMPEAO: " + campeao.getNome() + " ***");
                        System.out.println("Pais: " + campeao.getPais());
                        System.out.println("Tecnico: " + campeao.getTecnico());
                        System.out.println("Pontos: " + campeao.getPontos());
                        System.out.println("Gols Marcados: " + campeao.getGolsMarcados());
                    } else {
                        System.out.println("Campeonato ainda nao foi decidido!");
                    }
                }

                case 0 -> {
                    System.out.println("Saindo do sistema...");
                }

                default -> {
                    System.out.println("Opcao invalida!");
                }
            }
        } while (opcao != 0);

        scanner.close();
    }
}
