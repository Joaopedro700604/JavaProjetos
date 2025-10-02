package GerenciamentoDeTarefas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GerenciadorDeTarefas gerenciador = new GerenciadorDeTarefas();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==== SISTEMA DE GERENCIAMENTO DE TAREFAS ====");
            System.out.println("1. Adicionar Tarefa");
            System.out.println("2. Listar Todas as Tarefas");
            System.out.println("3. Listar Tarefas Pendentes");
            System.out.println("4. Listar Tarefas Concluidas");
            System.out.println("5. Marcar Tarefa como Concluida");
            System.out.println("6. Marcar Tarefa como Pendente");
            System.out.println("7. Editar Tarefa");
            System.out.println("8. Excluir Tarefa");
            System.out.println("9. Buscar Tarefas por Categoria");
            System.out.println("10. Estatisticas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    // Adicionar Tarefa
                    System.out.println("\n--- ADICIONAR NOVA TAREFA ---");

                    System.out.print("Descricao da tarefa: ");
                    String descricao = scanner.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = scanner.nextLine();

                    System.out.print("Prioridade (1-Baixa, 2-Media, 3-Alta): ");
                    int prioridade = scanner.nextInt();
                    scanner.nextLine();

                    if (prioridade < 1 || prioridade > 3) {
                        System.out.println("Prioridade invalida! Usando prioridade Media.");
                        prioridade = 2;
                    }

                    gerenciador.adicionarTarefa(descricao, categoria, prioridade);
                    break;

                case 2:
                    // Listar Todas as Tarefas
                    gerenciador.listarTodasTarefas();
                    break;

                case 3:
                    // Listar Tarefas Pendentes
                    gerenciador.listarTarefasPendentes();
                    break;

                case 4:
                    // Listar Tarefas Concluidas
                    gerenciador.listarTarefasConcluidas();
                    break;

                case 5:
                    // Marcar Tarefa como Concluida
                    if (gerenciador.getQuantidadeTarefas() == 0) {
                        System.out.println("Nenhuma tarefa cadastrada!");
                        break;
                    }

                    System.out.print("ID da tarefa para marcar como concluida: ");
                    int idConcluir = scanner.nextInt();
                    scanner.nextLine();

                    gerenciador.marcarTarefaConcluida(idConcluir);
                    break;

                case 6:
                    // Marcar Tarefa como Pendente
                    if (gerenciador.getQuantidadeTarefas() == 0) {
                        System.out.println("Nenhuma tarefa cadastrada!");
                        break;
                    }

                    System.out.print("ID da tarefa para marcar como pendente: ");
                    int idPendente = scanner.nextInt();
                    scanner.nextLine();

                    gerenciador.marcarTarefaPendente(idPendente);
                    break;

                case 7:
                    // Editar Tarefa
                    if (gerenciador.getQuantidadeTarefas() == 0) {
                        System.out.println("Nenhuma tarefa cadastrada!");
                        break;
                    }

                    System.out.print("ID da tarefa para editar: ");
                    int idEditar = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nova descricao: ");
                    String novaDescricao = scanner.nextLine();

                    System.out.print("Nova categoria: ");
                    String novaCategoria = scanner.nextLine();

                    System.out.print("Nova prioridade (1-Baixa, 2-Media, 3-Alta): ");
                    int novaPrioridade = scanner.nextInt();
                    scanner.nextLine();

                    gerenciador.editarTarefa(idEditar, novaDescricao, novaCategoria, novaPrioridade);
                    break;

                case 8:
                    // Excluir Tarefa
                    if (gerenciador.getQuantidadeTarefas() == 0) {
                        System.out.println("Nenhuma tarefa cadastrada!");
                        break;
                    }

                    System.out.print("ID da tarefa para excluir: ");
                    int idExcluir = scanner.nextInt();
                    scanner.nextLine();

                    gerenciador.excluirTarefa(idExcluir);
                    break;

                case 9:
                    // Buscar Tarefas por Categoria
                    if (gerenciador.getQuantidadeTarefas() == 0) {
                        System.out.println("Nenhuma tarefa cadastrada!");
                        break;
                    }

                    System.out.print("Categoria para buscar: ");
                    String categoriaBusca = scanner.nextLine();

                    gerenciador.buscarTarefasPorCategoria(categoriaBusca);
                    break;

                case 10:
                    // Estatisticas
                    gerenciador.mostrarEstatisticas();
                    break;

                case 0:
                    System.out.println("Saindo do sistema... Ate logo!");
                    break;

                default:
                    System.out.println("Opcao invalida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
