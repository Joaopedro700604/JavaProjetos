package SistemaDeVeículos;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Garagem {
    private List<Veiculos> veiculos;

    public Garagem() {
        this.veiculos = new ArrayList<>();
    }

    // Adicionar veículo
    public void adicionarVeiculo(Veiculos veiculo) {
        // Verificar se placa já existe
        if (buscarPorPlaca(veiculo.getPlaca()) != null) {
            System.out.println("Erro: Ja existe um veiculo com esta placa!");
            return;
        }
        veiculos.add(veiculo);
        System.out.println("Veiculo adicionado com sucesso!");
    }

    // Listar todos os veículos
    public void listarTodosVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veiculo cadastrado na garagem.");
            return;
        }

        System.out.println("\n=== TODOS OS VEICULOS ===");
        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println(i + " - " + veiculos.get(i));
        }
    }

    // Listar veículos por tipo
    public void listarVeiculosPorTipo(String tipo) {
        List<Veiculos> filtrados = veiculos.stream()
                .filter(v -> v.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());

        if (filtrados.isEmpty()) {
            System.out.println("Nenhum veiculo do tipo " + tipo + " encontrado.");
            return;
        }

        System.out.println("\n=== VEICULOS DO TIPO: " + tipo + " ===");
        for (int i = 0; i < filtrados.size(); i++) {
            System.out.println(i + " - " + filtrados.get(i));
        }
    }

    // Listar veículos disponíveis
    public void listarVeiculosDisponiveis() {
        List<Veiculos> disponiveis = veiculos.stream()
                .filter(Veiculos::isDisponivel)
                .collect(Collectors.toList());

        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum veiculo disponivel no momento.");
            return;
        }

        System.out.println("\n=== VEICULOS DISPONIVEIS ===");
        for (int i = 0; i < disponiveis.size(); i++) {
            System.out.println(i + " - " + disponiveis.get(i));
        }
    }

    // Buscar veículo por placa
    public Veiculos buscarPorPlaca(String placa) {
        return veiculos.stream()
                .filter(v -> v.getPlaca().equalsIgnoreCase(placa))
                .findFirst()
                .orElse(null);
    }

    // Buscar veículos por marca
    public void buscarPorMarca(String marca) {
        List<Veiculos> resultados = veiculos.stream()
                .filter(v -> v.getMarca().equalsIgnoreCase(marca))
                .collect(Collectors.toList());

        if (resultados.isEmpty()) {
            System.out.println("Nenhum veiculo da marca " + marca + " encontrado.");
            return;
        }

        System.out.println("\n=== VEICULOS DA MARCA: " + marca + " ===");
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(i + " - " + resultados.get(i));
        }
    }

    // Alterar disponibilidade do veículo
    public boolean alterarDisponibilidade(String placa, boolean disponivel) {
        Veiculos veiculo = buscarPorPlaca(placa);
        if (veiculo != null) {
            veiculo.setDisponivel(disponivel);
            System.out.println("Disponibilidade do veiculo " + placa + " alterada para: " +
                    (disponivel ? "DISPONIVEL" : "INDISPONIVEL"));
            return true;
        }
        System.out.println("Veiculo com placa " + placa + " nao encontrado.");
        return false;
    }

    // Calcular IPVA total de todos os veículos
    public double calcularIpvaTotal() {
        return veiculos.stream()
                .mapToDouble(Veiculos::calcularIpva)
                .sum();
    }

    // Remover veículo por índice
    public boolean removerVeiculo(int indice) {
        if (indice >= 0 && indice < veiculos.size()) {
            Veiculos removido = veiculos.remove(indice);
            System.out.println("Veiculo removido: " + removido.getMarca() + " " + removido.getModelo());
            return true;
        }
        System.out.println("Indice invalido!");
        return false;
    }

    // Estatísticas da garagem
    public void mostrarEstatisticas() {
        int total = veiculos.size();
        long carros = veiculos.stream().filter(v -> v instanceof Carro).count();
        long motos = veiculos.stream().filter(v -> v instanceof Moto).count();
        long caminhoes = veiculos.stream().filter(v -> v instanceof Caminhao).count();
        long disponiveis = veiculos.stream().filter(Veiculos::isDisponivel).count();
        double valorTotal = veiculos.stream().mapToDouble(Veiculos::getValor).sum();
        double ipvaTotal = calcularIpvaTotal();

        System.out.println("\n=== ESTATISTICAS DA GARAGEM ===");
        System.out.println("Total de veiculos: " + total);
        System.out.println("Carros: " + carros);
        System.out.println("Motos: " + motos);
        System.out.println("Caminhoes: " + caminhoes);
        System.out.println("Disponiveis: " + disponiveis);
        System.out.println("Valor total: R$ " + String.format("%.2f", valorTotal));
        System.out.println("IPVA total anual: R$ " + String.format("%.2f", ipvaTotal));
    }

    // Getter para quantidade de veículos
    public int getQuantidadeVeiculos() {
        return veiculos.size();
    }
}
