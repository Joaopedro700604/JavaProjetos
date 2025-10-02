package SistemaDeGerenciamentoEscolar;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EscolaService {
    private Map<String, Aluno> alunos;
    private Map<String, Professor> professores;
    private Map<String, Disciplina> disciplinas;

    public EscolaService() {
        this.alunos = new HashMap<>();
        this.professores = new HashMap<>();
        this.disciplinas = new HashMap<>();
        carregarDadosExemplo();
    }

    private void carregarDadosExemplo() {
        // Criar professores
        Professor prof1 = new Professor("P001", "João Silva", "joao@escola.com", "(11) 9999-9999",
                java.time.LocalDate.of(1980, 5, 15), "Rua A, 123",
                "123456", "Tecnologia", "Doutor", 5000.0);

        // Criar alunos
        Aluno aluno1 = new Aluno("A001", "Pedro Oliveira", "pedro@escola.com", "(11) 7777-7777",
                java.time.LocalDate.of(2000, 3, 10), "Rua C, 789",
                "2023001", "Sistemas de Informação", 3);

        Aluno aluno2 = new Aluno("A002", "Ana Costa", "ana@escola.com", "(11) 6666-6666",
                java.time.LocalDate.of(1999, 7, 25), "Av. D, 321",
                "2023002", "Administração", 2);

        // Criar disciplinas
        Disciplina disc1 = new Disciplina("D001", "Programação Java", 80, "Fundamentos de Java");
        Disciplina disc2 = new Disciplina("D002", "Banco de Dados", 60, "SQL e modelagem");

        // Adicionar ao sistema
        adicionarProfessor(prof1);
        adicionarAluno(aluno1);
        adicionarAluno(aluno2);
        adicionarDisciplina(disc1);
        adicionarDisciplina(disc2);

        // Matrículas básicas
        disc1.matricularAluno(aluno1);
        disc2.matricularAluno(aluno1);

        // Lançar notas básicas
        disc1.lancarNota(aluno1, 8.5);
        disc2.lancarNota(aluno1, 7.0);
    }

    // Gerenciamento de Alunos
    public void adicionarAluno(Aluno aluno) {
        alunos.put(aluno.getId(), aluno);
    }

    public Aluno buscarAluno(String id) {
        return alunos.get(id);
    }

    public List<Aluno> listarAlunos() {
        return new ArrayList<>(alunos.values());
    }

    // Gerenciamento de Professores
    public void adicionarProfessor(Professor professor) {
        professores.put(professor.getId(), professor);
    }

    public Professor buscarProfessor(String id) {
        return professores.get(id);
    }

    public List<Professor> listarProfessores() {
        return new ArrayList<>(professores.values());
    }

    // Gerenciamento de Disciplinas
    public void adicionarDisciplina(Disciplina disciplina) {
        disciplinas.put(disciplina.getCodigo(), disciplina);
    }

    public Disciplina buscarDisciplina(String codigo) {
        return disciplinas.get(codigo);
    }

    public List<Disciplina> listarDisciplinas() {
        return new ArrayList<>(disciplinas.values());
    }

    // Métodos básicos de relatório
    public int getQuantidadeAlunos() {
        return alunos.size();
    }

    public int getQuantidadeProfessores() {
        return professores.size();
    }

    public int getQuantidadeDisciplinas() {
        return disciplinas.size();
    }

    // Matricular aluno em disciplina
    public boolean matricularAluno(String idAluno, String codigoDisciplina) {
        Aluno aluno = buscarAluno(idAluno);
        Disciplina disciplina = buscarDisciplina(codigoDisciplina);

        if (aluno != null && disciplina != null) {
            disciplina.matricularAluno(aluno);
            return true;
        }
        return false;
    }

    // Atribuir professor a disciplina
    public boolean atribuirProfessor(String idProfessor, String codigoDisciplina) {
        Professor professor = buscarProfessor(idProfessor);
        Disciplina disciplina = buscarDisciplina(codigoDisciplina);

        if (professor != null && disciplina != null) {
            professor.adicionarDisciplina(disciplina);
            return true;
        }
        return false;
    }
}