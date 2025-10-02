package SistemaDeGerenciamentoEscolar;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Professor extends Pessoa {
    private String siape;
    private String departamento;
    private String titulacao;
    private double salario;
    private List<Disciplina> disciplinasMinistradas;

    public Professor(String id, String nome, String email, String telefone,
                     LocalDate dataNascimento, String endereco,
                     String siape, String departamento, String titulacao, double salario) {
        super(id, nome, email, telefone, dataNascimento, endereco);
        this.siape = siape;
        this.departamento = departamento;
        this.titulacao = titulacao;
        this.salario = salario;
        this.disciplinasMinistradas = new ArrayList<>();
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        if (!disciplinasMinistradas.contains(disciplina)) {
            disciplinasMinistradas.add(disciplina);
            disciplina.setProfessor(this);
        }
    }

    public void removerDisciplina(Disciplina disciplina) {
        disciplinasMinistradas.remove(disciplina);
        disciplina.setProfessor(null);
    }

    public int getQuantidadeDisciplinas() {
        return disciplinasMinistradas.size();
    }

    // Getters específicos
    public String getSiape() { return siape; }
    public String getDepartamento() { return departamento; }
    public String getTitulacao() { return titulacao; }
    public double getSalario() { return salario; }
    public List<Disciplina> getDisciplinasMinistradas() { return disciplinasMinistradas; }

    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public void setTitulacao(String titulacao) { this.titulacao = titulacao; }
    public void setSalario(double salario) { this.salario = salario; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | SIAPE: %s | Departamento: %s | Titulação: %s",
                siape, departamento, titulacao);
    }
}