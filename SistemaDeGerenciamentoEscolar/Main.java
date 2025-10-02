package SistemaDeGerenciamentoEscolar;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EscolaService escolaService = new EscolaService();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=================================");
            System.out.println("     SISTEMA ESCOLAR");
            System.out.println("=================================");
            System.out.println("1. Listar Alunos");
            System.out.println("2. Listar Professores");
            System.out.println("3. Listar Disciplinas");
            System.out.println("4. Buscar Aluno por ID");
            System.out.println("5. Buscar Professor por ID");
            System.out.println("6. Buscar Disciplina por Código");
            System.out.println("7. Adicionar Novo Aluno");
            System.out.println("8. Adicionar Novo Professor");
            System.out.println("9. Adicionar Nova Disciplina");
            System.out.println("10. Matricular Aluno em Disciplina");
            System.out.println("11. Atribuir Professor a Disciplina");
            System.out.println("12. Estatísticas da Escola");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> {
                    // LISTAR ALUNOS
                    System.out.println("\n--- ALUNOS ---");
                    List<Aluno> alunos = escolaService.listarAlunos();
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado!");
                    } else {
                        for (int i = 0; i < alunos.size(); i++) {
                            Aluno aluno = alunos.get(i);
                            System.out.println((i + 1) + ". " + aluno);
                        }
                    }
                }

                case 2 -> {
                    // LISTAR PROFESSORES
                    System.out.println("\n--- PROFESSORES ---");
                    List<Professor> professores = escolaService.listarProfessores();
                    if (professores.isEmpty()) {
                        System.out.println("Nenhum professor cadastrado!");
                    } else {
                        for (int i = 0; i < professores.size(); i++) {
                            Professor prof = professores.get(i);
                            System.out.println((i + 1) + ". " + prof);
                        }
                    }
                }

                case 3 -> {
                    // LISTAR DISCIPLINAS
                    System.out.println("\n--- DISCIPLINAS ---");
                    List<Disciplina> disciplinas = escolaService.listarDisciplinas();
                    if (disciplinas.isEmpty()) {
                        System.out.println("Nenhuma disciplina cadastrada!");
                    } else {
                        for (int i = 0; i < disciplinas.size(); i++) {
                            Disciplina disc = disciplinas.get(i);
                            System.out.println((i + 1) + ". " + disc);
                        }
                    }
                }

                case 4 -> {
                    // BUSCAR ALUNO POR ID
                    System.out.print("Digite o ID do aluno: ");
                    String id = scanner.nextLine();
                    Aluno aluno = escolaService.buscarAluno(id);
                    if (aluno != null) {
                        System.out.println("\nAluno encontrado:");
                        System.out.println(aluno);
                        System.out.println("Idade: " + aluno.calcularIdade() + " anos");
                        System.out.println("Disciplinas matriculadas: " + aluno.getDisciplinas().size());
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                }

                case 5 -> {
                    // BUSCAR PROFESSOR POR ID
                    System.out.print("Digite o ID do professor: ");
                    String id = scanner.nextLine();
                    Professor professor = escolaService.buscarProfessor(id);
                    if (professor != null) {
                        System.out.println("\nProfessor encontrado:");
                        System.out.println(professor);
                        System.out.println("Disciplinas ministradas: " + professor.getQuantidadeDisciplinas());
                    } else {
                        System.out.println("Professor não encontrado!");
                    }
                }

                case 6 -> {
                    // BUSCAR DISCIPLINA POR CÓDIGO
                    System.out.print("Digite o código da disciplina: ");
                    String codigo = scanner.nextLine();
                    Disciplina disciplina = escolaService.buscarDisciplina(codigo);
                    if (disciplina != null) {
                        System.out.println("\nDisciplina encontrada:");
                        System.out.println(disciplina);
                        System.out.println("Alunos matriculados: " + disciplina.getNotasAlunos().size());
                    } else {
                        System.out.println("Disciplina não encontrada!");
                    }
                }

                case 7 -> {
                    // ADICIONAR NOVO ALUNO
                    System.out.println("\n--- ADICIONAR NOVO ALUNO ---");
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Data de Nascimento (AAAA-MM-DD): ");
                    LocalDate dataNascimento = LocalDate.parse(scanner.nextLine());
                    System.out.print("Endereço: ");
                    String endereco = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Curso: ");
                    String curso = scanner.nextLine();
                    System.out.print("Período: ");
                    int periodo = scanner.nextInt();
                    scanner.nextLine();

                    Aluno aluno = new Aluno(id, nome, email, telefone, dataNascimento, endereco, matricula, curso, periodo);
                    escolaService.adicionarAluno(aluno);
                    System.out.println("Aluno adicionado com sucesso!");
                }

                case 8 -> {
                    // ADICIONAR NOVO PROFESSOR
                    System.out.println("\n--- ADICIONAR NOVO PROFESSOR ---");
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Data de Nascimento (AAAA-MM-DD): ");
                    LocalDate dataNascimento = LocalDate.parse(scanner.nextLine());
                    System.out.print("Endereço: ");
                    String endereco = scanner.nextLine();
                    System.out.print("SIAPE: ");
                    String siape = scanner.nextLine();
                    System.out.print("Departamento: ");
                    String departamento = scanner.nextLine();
                    System.out.print("Titulação: ");
                    String titulacao = scanner.nextLine();
                    System.out.print("Salário: R$ ");
                    double salario = scanner.nextDouble();
                    scanner.nextLine();

                    Professor professor = new Professor(id, nome, email, telefone, dataNascimento, endereco, siape, departamento, titulacao, salario);
                    escolaService.adicionarProfessor(professor);
                    System.out.println("Professor adicionado com sucesso!");
                }

                case 9 -> {
                    // ADICIONAR NOVA DISCIPLINA
                    System.out.println("\n--- ADICIONAR NOVA DISCIPLINA ---");
                    System.out.print("Código: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Carga Horária: ");
                    int cargaHoraria = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Ementa: ");
                    String ementa = scanner.nextLine();

                    Disciplina disciplina = new Disciplina(codigo, nome, cargaHoraria, ementa);
                    escolaService.adicionarDisciplina(disciplina);
                    System.out.println("Disciplina adicionada com sucesso!");
                }

                case 10 -> {
                    // MATRICULAR ALUNO EM DISCIPLINA
                    System.out.println("\n--- MATRICULAR ALUNO EM DISCIPLINA ---");
                    System.out.print("ID do Aluno: ");
                    String idAluno = scanner.nextLine();
                    System.out.print("Código da Disciplina: ");
                    String codigoDisc = scanner.nextLine();

                    if (escolaService.matricularAluno(idAluno, codigoDisc)) {
                        System.out.println("Aluno matriculado com sucesso!");
                    } else {
                        System.out.println("Erro ao matricular aluno!");
                    }
                }

                case 11 -> {
                    // ATRIBUIR PROFESSOR A DISCIPLINA
                    System.out.println("\n--- ATRIBUIR PROFESSOR A DISCIPLINA ---");
                    System.out.print("ID do Professor: ");
                    String idProfessor = scanner.nextLine();
                    System.out.print("Código da Disciplina: ");
                    String codigoDisc = scanner.nextLine();

                    if (escolaService.atribuirProfessor(idProfessor, codigoDisc)) {
                        System.out.println("Professor atribuído com sucesso!");
                    } else {
                        System.out.println("Erro ao atribuir professor!");
                    }
                }

                case 12 -> {
                    // ESTATÍSTICAS DA ESCOLA
                    System.out.println("\n--- ESTATÍSTICAS DA ESCOLA ---");
                    System.out.println("Quantidade de Alunos: " + escolaService.getQuantidadeAlunos());
                    System.out.println("Quantidade de Professores: " + escolaService.getQuantidadeProfessores());
                    System.out.println("Quantidade de Disciplinas: " + escolaService.getQuantidadeDisciplinas());
                }

                case 0 -> {
                    System.out.println("Saindo do sistema...");
                }

                default -> {
                    System.out.println("Opção inválida!");
                }
            }
        } while (opcao != 0);

        scanner.close();
    }
}
