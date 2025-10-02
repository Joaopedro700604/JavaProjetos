package Biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==== SISTEMA BIBLIOTECA ====");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar todos os itens");
            System.out.println("3 - Emprestar item");
            System.out.println("4 - Devolver item");
            System.out.println("5 - Remover item");
            System.out.println("6 - Buscar por titulo");
            System.out.println("7 - Buscar por autor");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    // Adicionar livro
                    System.out.println("\n=== ADICIONAR LIVRO ===");

                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("Codigo: ");
                    String codigo = scanner.nextLine();

                    // Verificar se codigo ja existe
                    if (biblioteca.codigoExiste(codigo)) {
                        System.out.println("Erro: Ja existe um item com este codigo!");
                        break;
                    }

                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Ano de publicacao: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();

                    // Criar e adicionar o livro
                    Livro novoLivro = new Livro(titulo, autor, codigo, isbn, ano);
                    biblioteca.adicionarItem(novoLivro);
                    System.out.println("Livro adicionado com sucesso!");
                    break;

                case 2:
                    // Listar todos os itens
                    biblioteca.listarItens();
                    break;

                case 3:
                    // Emprestar item
                    if (biblioteca.getQuantidadeItens() == 0) {
                        System.out.println("Biblioteca vazia!");
                        break;
                    }

                    System.out.print("Indice do item para emprestimo: ");
                    int indiceEmprestar = scanner.nextInt();
                    scanner.nextLine();

                    if (biblioteca.emprestarItem(indiceEmprestar)) {
                        System.out.println("Item emprestado com sucesso!");
                    } else {
                        System.out.println("Nao foi possivel emprestar o item!");
                    }
                    break;

                case 4:
                    // Devolver item
                    if (biblioteca.getQuantidadeItens() == 0) {
                        System.out.println("Biblioteca vazia!");
                        break;
                    }

                    System.out.print("Indice do item para devolucao: ");
                    int indiceDevolver = scanner.nextInt();
                    scanner.nextLine();

                    if (biblioteca.devolverItem(indiceDevolver)) {
                        System.out.println("Item devolvido com sucesso!");
                    } else {
                        System.out.println("Nao foi possivel devolver o item!");
                    }
                    break;

                case 5:
                    // Remover item
                    if (biblioteca.getQuantidadeItens() == 0) {
                        System.out.println("Biblioteca vazia!");
                        break;
                    }

                    System.out.print("Indice do item para remover: ");
                    int indiceRemover = scanner.nextInt();
                    scanner.nextLine();

                    if (biblioteca.removerItem(indiceRemover)) {
                        System.out.println("Item removido com sucesso!");
                    } else {
                        System.out.println("Nao foi possivel remover o item!");
                    }
                    break;

                case 6:
                    // Buscar por titulo
                    System.out.print("Digite o titulo para buscar: ");
                    String tituloBusca = scanner.nextLine();
                    biblioteca.buscarPorTitulo(tituloBusca);
                    break;

                case 7:
                    // Buscar por autor
                    System.out.print("Digite o autor para buscar: ");
                    String autorBusca = scanner.nextLine();
                    biblioteca.buscarPorAutor(autorBusca);
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}