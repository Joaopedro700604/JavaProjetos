package SistemaDeGerenciamentoEscolar;

import java.util.HashMap;
import java.util.Map;

public class Disciplina {
    private String codigo;
    private String nome;
    private int cargaHoraria;
    private String ementa;
    private Professor professor;
    private Map<Aluno, Double> notasAlunos;

    public Disciplina(String codigo, String nome, int cargaHoraria, String ementa) {
        this.codigo = codigo;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.ementa = ementa;
        this.notasAlunos = new HashMap<>();
    }

    public void matricularAluno(Aluno aluno) {
        if (!notasAlunos.containsKey(aluno)) {
            notasAlunos.put(aluno, 0.0);
            aluno.matricularDisciplina(this);
        }
    }

    public void lancarNota(Aluno aluno, double nota) {
        if (notasAlunos.containsKey(aluno)) {
            notasAlunos.put(aluno, Math.max(0, Math.min(10, nota)));
        }
    }

    public double getMediaAluno(Aluno aluno) {
        return notasAlunos.getOrDefault(aluno, 0.0);
    }

    public boolean alunoAprovado(Aluno aluno) {
        return getMediaAluno(aluno) >= 6.0;
    }

    public double getMediaTurma() {
        if (notasAlunos.isEmpty()) return 0.0;

        double soma = 0;
        for (double nota : notasAlunos.values()) {
            soma += nota;
        }
        return soma / notasAlunos.size();
    }

    // Getters e Setters
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public int getCargaHoraria() { return cargaHoraria; }
    public String getEmenta() { return ementa; }
    public Professor getProfessor() { return professor; }
    public Map<Aluno, Double> getNotasAlunos() { return notasAlunos; }

    public void setProfessor(Professor professor) { this.professor = professor; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }

    @Override
    public String toString() {
        String professorNome = professor != null ? professor.getNome() : "Sem professor";
        return String.format("Código: %s | Nome: %s | CH: %d h | Professor: %s | Alunos: %d",
                codigo, nome, cargaHoraria, professorNome, notasAlunos.size());
    }
}