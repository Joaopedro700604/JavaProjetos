package SistemaDeGerenciamentoEscolar;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa {
    private String matricula;
    private String curso;
    private int periodo;
    private List<Disciplina> disciplinas;
    private double mediaGeral;

    public Aluno(String id, String nome, String email, String telefone,
                 LocalDate dataNascimento, String endereco,
                 String matricula, String curso, int periodo) {
        super(id, nome, email, telefone, dataNascimento, endereco);
        this.matricula = matricula;
        this.curso = curso;
        this.periodo = periodo;
        this.disciplinas = new ArrayList<>();
        this.mediaGeral = 0.0;
    }

    public void matricularDisciplina(Disciplina disciplina) {
        if (!disciplinas.contains(disciplina)) {
            disciplinas.add(disciplina);
        }
    }

    public void trancarDisciplina(Disciplina disciplina) {
        disciplinas.remove(disciplina);
    }

    public void calcularMediaGeral() {
        if (disciplinas.isEmpty()) {
            mediaGeral = 0.0;
            return;
        }

        double soma = 0;
        for (Disciplina disc : disciplinas) {
            soma += disc.getMediaAluno(this);
        }
        mediaGeral = soma / disciplinas.size();
    }

    // Getters específicos
    public String getMatricula() { return matricula; }
    public String getCurso() { return curso; }
    public int getPeriodo() { return periodo; }
    public List<Disciplina> getDisciplinas() { return disciplinas; }
    public double getMediaGeral() { return mediaGeral; }

    public void setCurso(String curso) { this.curso = curso; }
    public void setPeriodo(int periodo) { this.periodo = periodo; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Matrícula: %s | Curso: %s | Período: %d",
                matricula, curso, periodo);
    }
}
