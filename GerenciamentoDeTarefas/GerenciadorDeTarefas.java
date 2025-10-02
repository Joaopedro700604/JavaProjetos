package GerenciamentoDeTarefas;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GerenciadorDeTarefas {
    private List<Tarefa> tarefas;
    private int proximoId;

    public GerenciadorDeTarefas() {
        this.tarefas = new ArrayList<>();
        this.proximoId = 1;
    }

    // Criar nova tarefa
    public void adicionarTarefa(String descricao, String categoria, int prioridade) {
        Tarefa novaTarefa = new Tarefa(proximoId, descricao, categoria, prioridade);
        tarefas.add(novaTarefa);
        proximoId++;
        System.out.println("Tarefa adicionada com sucesso! ID: " + novaTarefa.getId());
    }

    // Listar todas as tarefas
    public void listarTodasTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        System.out.println("\n=== TODAS AS TAREFAS ===");
        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    // Listar tarefas pendentes
    public void listarTarefasPendentes() {
        List<Tarefa> pendentes = tarefas.stream()
                .filter(tarefa -> !tarefa.isConcluida())
                .collect(Collectors.toList());

        if (pendentes.isEmpty()) {
            System.out.println("Nenhuma tarefa pendente.");
            return;
        }

        System.out.println("\n=== TAREFAS PENDENTES ===");
        for (Tarefa tarefa : pendentes) {
            System.out.println(tarefa);
        }
    }

    // Listar tarefas concluídas
    public void listarTarefasConcluidas() {
        List<Tarefa> concluidas = tarefas.stream()
                .filter(Tarefa::isConcluida)
                .collect(Collectors.toList());

        if (concluidas.isEmpty()) {
            System.out.println("Nenhuma tarefa concluida.");
            return;
        }

        System.out.println("\n=== TAREFAS CONCLUIDAS ===");
        for (Tarefa tarefa : concluidas) {
            System.out.println(tarefa);
        }
    }

    // Buscar tarefa por ID
    public Tarefa buscarTarefaPorId(int id) {
        return tarefas.stream()
                .filter(tarefa -> tarefa.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Buscar tarefas por categoria
    public void buscarTarefasPorCategoria(String categoria) {
        List<Tarefa> tarefasCategoria = tarefas.stream()
                .filter(tarefa -> tarefa.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());

        if (tarefasCategoria.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada na categoria: " + categoria);
            return;
        }

        System.out.println("\n=== TAREFAS DA CATEGORIA: " + categoria.toUpperCase() + " ===");
        for (Tarefa tarefa : tarefasCategoria) {
            System.out.println(tarefa);
        }
    }

    // Marcar tarefa como concluída
    public boolean marcarTarefaConcluida(int id) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null && !tarefa.isConcluida()) {
            tarefa.marcarComoConcluida();
            System.out.println("Tarefa " + id + " marcada como concluida!");
            return true;
        } else if (tarefa != null && tarefa.isConcluida()) {
            System.out.println("Tarefa " + id + " ja esta concluida!");
        } else {
            System.out.println("Tarefa " + id + " nao encontrada!");
        }
        return false;
    }

    // Marcar tarefa como pendente
    public boolean marcarTarefaPendente(int id) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null && tarefa.isConcluida()) {
            tarefa.marcarComoPendente();
            System.out.println("Tarefa " + id + " marcada como pendente!");
            return true;
        } else if (tarefa != null && !tarefa.isConcluida()) {
            System.out.println("Tarefa " + id + " ja esta pendente!");
        } else {
            System.out.println("Tarefa " + id + " nao encontrada!");
        }
        return false;
    }

    // Editar tarefa
    public boolean editarTarefa(int id, String novaDescricao, String novaCategoria, int novaPrioridade) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            tarefa.setDescricao(novaDescricao);
            tarefa.setCategoria(novaCategoria);
            tarefa.setPrioridade(novaPrioridade);
            System.out.println("Tarefa " + id + " editada com sucesso!");
            return true;
        }
        System.out.println("Tarefa " + id + " nao encontrada!");
        return false;
    }

    // Excluir tarefa
    public boolean excluirTarefa(int id) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            tarefas.remove(tarefa);
            System.out.println("Tarefa " + id + " excluida com sucesso!");
            return true;
        }
        System.out.println("Tarefa " + id + " nao encontrada!");
        return false;
    }

    // Estatísticas
    public void mostrarEstatisticas() {
        int total = tarefas.size();
        long concluidas = tarefas.stream().filter(Tarefa::isConcluida).count();
        long pendentes = total - concluidas;

        System.out.println("\n=== ESTATISTICAS ===");
        System.out.println("Total de tarefas: " + total);
        System.out.println("Tarefas concluidas: " + concluidas);
        System.out.println("Tarefas pendentes: " + pendentes);

        if (total > 0) {
            double percentual = (concluidas * 100.0) / total;
            System.out.println("Percentual de conclusao: " + String.format("%.1f", percentual) + "%");
        }
    }

    // Getter para quantidade de tarefas
    public int getQuantidadeTarefas() {
        return tarefas.size();
    }
}