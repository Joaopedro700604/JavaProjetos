package SistemaDeGerenciamentoEscolar;

import java.time.LocalDate;

public class Pessoa {
    protected String id;
    protected String nome;
    protected String email;
    protected String telefone;
    protected LocalDate dataNascimento;
    protected String endereco;

    public Pessoa(String id, String nome, String email, String telefone,
                  LocalDate dataNascimento, String endereco) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
    }

    // Métodos comuns a todas as pessoas
    public int calcularIdade() {
        return LocalDate.now().getYear() - dataNascimento.getYear();
    }

    public boolean ehMaiorDeIdade() {
        return calcularIdade() >= 18;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getEndereco() { return endereco; }

    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        return String.format("ID: %s | Nome: %s | Email: %s | Telefone: %s",
                id, nome, email, telefone);
    }
}

