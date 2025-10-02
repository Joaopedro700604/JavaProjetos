package GerenciamentoDeSeries_Filmes;


import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CatalogoService catalogoService = new CatalogoService();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=================================");
            System.out.println("   CATÁLOGO DE SÉRIES E FILMES");
            System.out.println("     E PERSONAGENS FAVORITOS");
            System.out.println("=================================");
            System.out.println("1. Listar Todas as Midias");
            System.out.println("2. Listar Filmes");
            System.out.println("3. Listar Series");
            System.out.println("4. Listar Todos os Personagens");
            System.out.println("5. Listar Personagens Favoritos [FAV]");
            System.out.println("6. Buscar Midia por ID");
            System.out.println("7. Buscar Personagem por ID");
            System.out.println("8. Adicionar Novo Filme");
            System.out.println("9. Adicionar Nova Serie");
            System.out.println("10. Adicionar Novo Personagem");
            System.out.println("11. Marcar Midia como Assistida");
            System.out.println("12. Avaliar Midia");
            System.out.println("13. Marcar/Desmarcar Personagem Favorito");
            System.out.println("14. Adicionar Personagem a Midia");
            System.out.println("15. Estatisticas do Catalogo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.println("\n--- TODAS AS MIDIAS ---");
                    List<Midia> midias = catalogoService.listarTodasMidias();
                    if (midias.isEmpty()) {
                        System.out.println("Nenhuma midia cadastrada!");
                    } else {
                        for (int i = 0; i < midias.size(); i++) {
                            Midia midia = midias.get(i);
                            String tipo = midia instanceof Filme ? "[FILME]" : "[SERIE]";
                            String assistido = midia.isAssistido() ? "[ASSISTIDO]" : "[NAO ASSISTIDO]";
                            System.out.printf("%d. %s %s %s (%d personagens)\n",
                                    i + 1, tipo, assistido, midia, midia.getPersonagens().size());
                        }
                    }
                }

                case 2 -> {
                    System.out.println("\n--- FILMES ---");
                    List<Filme> filmes = catalogoService.listarFilmes();
                    if (filmes.isEmpty()) {
                        System.out.println("Nenhum filme cadastrado!");
                    } else {
                        for (int i = 0; i < filmes.size(); i++) {
                            Filme filme = filmes.get(i);
                            String assistido = filme.isAssistido() ? "[ASSISTIDO]" : "[NAO ASSISTIDO]";
                            System.out.printf("%d. %s %s | %d min | Diretor: %s\n",
                                    i + 1, assistido, filme, filme.getDuracao(), filme.getDiretor());
                        }
                    }
                }

                case 3 -> {
                    System.out.println("\n--- SERIES ---");
                    List<Serie> series = catalogoService.listarSeries();
                    if (series.isEmpty()) {
                        System.out.println("Nenhuma serie cadastrada!");
                    } else {
                        for (int i = 0; i < series.size(); i++) {
                            Serie serie = series.get(i);
                            String assistido = serie.isAssistido() ? "[ASSISTIDO]" : "[NAO ASSISTIDO]";
                            System.out.printf("%d. %s %s | %d temporadas | Criador: %s\n",
                                    i + 1, assistido, serie, serie.getTemporadas(), serie.getCriador());
                        }
                    }
                }

                case 4 -> {
                    System.out.println("\n--- TODOS OS PERSONAGENS ---");
                    List<Personagem> personagens = catalogoService.listarPersonagens();
                    if (personagens.isEmpty()) {
                        System.out.println("Nenhum personagem cadastrado!");
                    } else {
                        for (int i = 0; i < personagens.size(); i++) {
                            Personagem p = personagens.get(i);
                            String favorito = p.isFavorito() ? "[FAVORITO]" : "";
                            System.out.println((i + 1) + ". " + favorito + " " + p);
                        }
                    }
                }

                case 5 -> {
                    System.out.println("\n--- PERSONAGENS FAVORITOS ---");
                    List<Personagem> favoritos = catalogoService.listarPersonagensFavoritos();
                    if (favoritos.isEmpty()) {
                        System.out.println("Nenhum personagem favorito!");
                    } else {
                        for (int i = 0; i < favoritos.size(); i++) {
                            Personagem p = favoritos.get(i);
                            System.out.printf("%d. [FAVORITO] %s - %s (%s)\n",
                                    i + 1, p.getNome(), p.getAtor(), p.getMidia());
                        }
                    }
                }

                case 6 -> {
                    System.out.print("Digite o ID da midia: ");
                    String id = scanner.nextLine();
                    Midia midia = catalogoService.buscarMidia(id);
                    if (midia != null) {
                        System.out.println("\n" + midia.getDetalhes());
                        if (!midia.getPersonagens().isEmpty()) {
                            System.out.println("\nPersonagens:");
                            for (Personagem p : midia.getPersonagens()) {
                                String favorito = p.isFavorito() ? "[FAVORITO] " : "";
                                System.out.println("  - " + favorito + p.getNome() + " - " + p.getAtor());
                            }
                        }
                    } else {
                        System.out.println("Midia nao encontrada!");
                    }
                }

                case 7 -> {
                    System.out.print("Digite o ID do personagem: ");
                    String id = scanner.nextLine();
                    Personagem personagem = catalogoService.buscarPersonagem(id);
                    if (personagem != null) {
                        System.out.println("\n" + personagem.getDetalhes());
                    } else {
                        System.out.println("Personagem nao encontrado!");
                    }
                }

                case 8 -> {
                    System.out.println("\n--- ADICIONAR NOVO FILME ---");
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Genero: ");
                    String genero = scanner.nextLine();
                    System.out.print("Duracao (minutos): ");
                    int duracao = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Diretor: ");
                    String diretor = scanner.nextLine();

                    Filme filme = new Filme(id, titulo, ano, genero, duracao, diretor);
                    catalogoService.adicionarMidia(filme);
                    System.out.println("Filme adicionado com sucesso!");
                }

                case 9 -> {
                    System.out.println("\n--- ADICIONAR NOVA SERIE ---");
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Genero: ");
                    String genero = scanner.nextLine();
                    System.out.print("Numero de temporadas: ");
                    int temporadas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Episodios por temporada: ");
                    int episodios = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Criador: ");
                    String criador = scanner.nextLine();

                    Serie serie = new Serie(id, titulo, ano, genero, temporadas, episodios, criador);
                    catalogoService.adicionarMidia(serie);
                    System.out.println("Serie adicionada com sucesso!");
                }

                case 10 -> {
                    System.out.println("\n--- ADICIONAR NOVO PERSONAGEM ---");
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Nome do Personagem: ");
                    String nome = scanner.nextLine();
                    System.out.print("Ator: ");
                    String ator = scanner.nextLine();
                    System.out.print("Serie/Filme: ");
                    String midia = scanner.nextLine();
                    System.out.print("Categoria (Protagonista/Antagonista/Coadjuvante): ");
                    String categoria = scanner.nextLine();
                    System.out.print("Descricao: ");
                    String descricao = scanner.nextLine();

                    Personagem personagem = new Personagem(id, nome, ator, midia, descricao, categoria);
                    catalogoService.adicionarPersonagem(personagem);
                    System.out.println("Personagem adicionado com sucesso!");
                }

                case 11 -> {
                    System.out.print("Digite o ID da midia para marcar como assistida: ");
                    String id = scanner.nextLine();
                    if (catalogoService.marcarComoAssistido(id)) {
                        System.out.println("Midia marcada como assistida!");
                    } else {
                        System.out.println("Midia nao encontrada!");
                    }
                }

                case 12 -> {
                    System.out.print("Digite o ID da midia: ");
                    String id = scanner.nextLine();
                    System.out.print("Nota (0-10): ");
                    double nota = scanner.nextDouble();
                    scanner.nextLine();

                    if (catalogoService.avaliarMidia(id, nota)) {
                        System.out.println("Avaliacao registrada!");
                    } else {
                        System.out.println("Midia nao encontrada!");
                    }
                }

                case 13 -> {
                    System.out.print("ID do Personagem: ");
                    String id = scanner.nextLine();
                    Personagem personagem = catalogoService.buscarPersonagem(id);
                    if (personagem != null) {
                        if (personagem.isFavorito()) {
                            catalogoService.desmarcarPersonagemFavorito(id);
                            System.out.println("Personagem removido dos favoritos!");
                        } else {
                            catalogoService.marcarPersonagemFavorito(id);
                            System.out.println("Personagem adicionado aos favoritos!");
                        }
                    } else {
                        System.out.println("Personagem nao encontrado!");
                    }
                }

                case 14 -> {
                    System.out.print("ID do Personagem: ");
                    String idPersonagem = scanner.nextLine();
                    System.out.print("ID da Midia: ");
                    String idMidia = scanner.nextLine();

                    if (catalogoService.adicionarPersonagemAMidia(idPersonagem, idMidia)) {
                        System.out.println("Personagem adicionado a midia!");
                    } else {
                        System.out.println("Personagem ou midia nao encontrados!");
                    }
                }

                case 15 -> {
                    System.out.println("\n--- ESTATISTICAS DO CATALOGO ---");
                    System.out.println("Total de midias: " + catalogoService.getQuantidadeMidias());
                    System.out.println("Filmes: " + catalogoService.getQuantidadeFilmes());
                    System.out.println("Series: " + catalogoService.getQuantidadeSeries());
                    System.out.println("Personagens: " + catalogoService.getQuantidadePersonagens());
                    System.out.println("Personagens favoritos: " + catalogoService.getQuantidadePersonagensFavoritos());
                    System.out.println("Midias assistidas: " + catalogoService.getQuantidadeAssistidos());

                    Midia melhor = catalogoService.getMidiaMaisBemAvaliada();
                    if (melhor != null) {
                        System.out.println("Melhor avaliada: " + melhor.getTitulo() + " ★ " + melhor.getAvaliacao());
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