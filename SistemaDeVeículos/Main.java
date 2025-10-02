package SistemaDeVeículos;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Garagem garagem = new Garagem();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==========================================");
            System.out.println("          SISTEMA DE GERENCIAMENTO");
            System.out.println("                DE VEICULOS");
            System.out.println("==========================================");
            System.out.println("1. Adicionar Carro");
            System.out.println("2. Adicionar Moto");
            System.out.println("3. Adicionar Caminhao");
            System.out.println("4. Listar Todos os Veiculos");
            System.out.println("5. Listar Veiculos por Tipo");
            System.out.println("6. Listar Veiculos Disponiveis");
            System.out.println("7. Buscar Veiculo por Placa");
            System.out.println("8. Buscar Veiculos por Marca");
            System.out.println("9. Alterar Disponibilidade");
            System.out.println("10. Remover Veiculo");
            System.out.println("11. Estatisticas da Garagem");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1 -> {
                    // ADICIONAR CARRO
                    System.out.println("\n--- ADICIONAR CARRO ---");
                    System.out.print("Placa: ");
                    String placa = scanner.nextLine();
                    System.out.print("Marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    System.out.print("Valor: R$ ");
                    double valor = scanner.nextDouble();
                    System.out.print("Numero de portas: ");
                    int portas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Tipo de combustivel: ");
                    String combustivel = scanner.nextLine();
                    System.out.print("Capacidade de passageiros: ");
                    int passageiros = scanner.nextInt();
                    scanner.nextLine();

                    Carro carro = new Carro(placa, marca, modelo, ano, valor, portas, combustivel, passageiros);
                    garagem.adicionarVeiculo(carro);
                }

                case 2 -> {
                    // ADICIONAR MOTO
                    System.out.println("\n--- ADICIONAR MOTO ---");
                    System.out.print("Placa: ");
                    String placa = scanner.nextLine();
                    System.out.print("Marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    System.out.print("Valor: R$ ");
                    double valor = scanner.nextDouble();
                    System.out.print("Cilindradas: ");
                    int cilindradas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Tipo de partida: ");
                    String partida = scanner.nextLine();

                    Moto moto = new Moto(placa, marca, modelo, ano, valor, cilindradas, partida);
                    garagem.adicionarVeiculo(moto);
                }

                case 3 -> {
                    // ADICIONAR CAMINHAO
                    System.out.println("\n--- ADICIONAR CAMINHAO ---");
                    System.out.print("Placa: ");
                    String placa = scanner.nextLine();
                    System.out.print("Marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    System.out.print("Valor: R$ ");
                    double valor = scanner.nextDouble();
                    System.out.print("Capacidade de carga (ton): ");
                    double carga = scanner.nextDouble();
                    System.out.print("Numero de eixos: ");
                    int eixos = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Tipo de carroceria: ");
                    String carroceria = scanner.nextLine();

                    Caminhao caminhao = new Caminhao(placa, marca, modelo, ano, valor, carga, eixos, carroceria);
                    garagem.adicionarVeiculo(caminhao);
                }

                case 4 -> {
                    // LISTAR TODOS OS VEICULOS
                    garagem.listarTodosVeiculos();
                }

                case 5 -> {
                    // LISTAR POR TIPO
                    System.out.print("Digite o tipo (CARRO, MOTO ou CAMINHAO): ");
                    String tipo = scanner.nextLine().toUpperCase();
                    garagem.listarVeiculosPorTipo(tipo);
                }

                case 6 -> {
                    // LISTAR VEICULOS DISPONIVEIS
                    garagem.listarVeiculosDisponiveis();
                }

                case 7 -> {
                    // BUSCAR POR PLACA
                    System.out.print("Digite a placa: ");
                    String placa = scanner.nextLine();
                    Veiculos veiculo = garagem.buscarPorPlaca(placa);
                    if (veiculo != null) {
                        System.out.println("Veiculo encontrado: " + veiculo);
                    } else {
                        System.out.println("Veiculo nao encontrado!");
                    }
                }

                case 8 -> {
                    // BUSCAR POR MARCA
                    System.out.print("Digite a marca: ");
                    String marca = scanner.nextLine();
                    garagem.buscarPorMarca(marca);
                }

                case 9 -> {
                    // ALTERAR DISPONIBILIDADE
                    System.out.print("Digite a placa do veiculo: ");
                    String placa = scanner.nextLine();
                    System.out.print("Disponivel? (true/false): ");
                    boolean disponivel = scanner.nextBoolean();
                    scanner.nextLine();
                    garagem.alterarDisponibilidade(placa, disponivel);
                }

                case 10 -> {
                    // REMOVER VEICULO
                    if (garagem.getQuantidadeVeiculos() == 0) {
                        System.out.println("Nenhum veiculo cadastrado!");
                    } else {
                        garagem.listarTodosVeiculos();
                        System.out.print("Digite o indice do veiculo para remover: ");
                        int indice = scanner.nextInt();
                        scanner.nextLine();
                        garagem.removerVeiculo(indice);
                    }
                }

                case 11 -> {
                    // ESTATISTICAS DA GARAGEM
                    garagem.mostrarEstatisticas();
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