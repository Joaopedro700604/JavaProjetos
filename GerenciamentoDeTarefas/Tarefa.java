package GerenciamentoDeTarefas;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarefa {
    private int id;
    private String descricao;
    private LocalDate dataCriacao;
    private LocalDate dataConclusao;
    private boolean concluida;
    private String categoria;
    private int prioridade; // 1-Baixa, 2-Média, 3-Alta

    public Tarefa(int id, String descricao, String categoria, int prioridade) {
        this.id = id;
        this.descricao = descricao;
        this.categoria = categoria;
        this.prioridade = prioridade;
        this.dataCriacao = LocalDate.now();
        this.concluida = false;
        this.dataConclusao = null;
    }

    // Getters
    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public LocalDate getDataCriacao() { return dataCriacao; }
    public LocalDate getDataConclusao() { return dataConclusao; }
    public boolean isConcluida() { return concluida; }
    public String getCategoria() { return categoria; }
    public int getPrioridade() { return prioridade; }

    // Setters
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }

    // Métodos de negócio
    public void marcarComoConcluida() {
        this.concluida = true;
        this.dataConclusao = LocalDate.now();
    }

    public void marcarComoPendente() {
        this.concluida = false;
        this.dataConclusao = null;
    }

    public String getPrioridadeTexto() {
        switch (prioridade) {
            case 1: return "Baixa";
            case 2: return "Media";
            case 3: return "Alta";
            default: return "Desconhecida";
        }
    }

    public String getStatus() {
        return concluida ? "CONCLUIDA" : "PENDENTE";
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataCriacaoStr = dataCriacao.format(formatter);
        String dataConclusaoStr = dataConclusao != null ? dataConclusao.format(formatter) : "N/A";

        return String.format("[%d] %s | Categoria: %s | Prioridade: %s | Criada: %s | Status: %s | Concluida: %s",
                id, descricao, categoria, getPrioridadeTexto(), dataCriacaoStr, getStatus(), dataConclusaoStr);
    }
}