package GerenciamentoDeSeries_Filmes;

import java.util.ArrayList;
import java.util.List;

public abstract class Midia {
    protected String id;
    protected String titulo;
    protected int ano;
    protected String genero;
    protected double avaliacao;
    protected List<Personagem> personagens;
    protected boolean assistido;

    public Midia(String id, String titulo, int ano, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.ano = ano;
        this.genero = genero;
        this.avaliacao = 0.0;
        this.personagens = new ArrayList<>();
        this.assistido = false;
    }

    // Métodos comuns a todas as mídias
    public void adicionarPersonagem(Personagem personagem) {
        personagens.add(personagem);
    }

    public void removerPersonagem(Personagem personagem) {
        personagens.remove(personagem);
    }

    public void marcarComoAssistido() {
        this.assistido = true;
    }

    public void avaliar(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.avaliacao = nota;
        }
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getAno() { return ano; }
    public String getGenero() { return genero; }
    public double getAvaliacao() { return avaliacao; }
    public List<Personagem> getPersonagens() { return personagens; }
    public boolean isAssistido() { return assistido; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setGenero(String genero) { this.genero = genero; }

    @Override
    public String toString() {
        return String.format("%s - %s (%d) | %s | ★ %.1f",
                id, titulo, ano, genero, avaliacao);
    }

    public abstract String getDetalhes();
}