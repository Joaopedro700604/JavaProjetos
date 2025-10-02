package GerenciamentoDeSeries_Filmes;

public class Personagem {
    private String id;
    private String nome;
    private String ator;
    private String midia; // Série ou filme onde aparece
    private String descricao;
    private boolean favorito;
    private String categoria; // Protagonista, Antagonista, Coadjuvante

    public Personagem(String id, String nome, String ator, String midia, String descricao, String categoria) {
        this.id = id;
        this.nome = nome;
        this.ator = ator;
        this.midia = midia;
        this.descricao = descricao;
        this.categoria = categoria;
        this.favorito = false;
    }

    // Métodos
    public void marcarComoFavorito() {
        this.favorito = true;
    }

    public void desmarcarFavorito() {
        this.favorito = false;
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getAtor() {
        return ator;
    }

    public String getMidia() {
        return midia;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAtor(String ator) {
        this.ator = ator;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        String Favorito = favorito ? " " : "";
        return String.format("%s%s - %s | Ator: %s | %s | %s",
                Favorito, id, nome, ator, midia, categoria);
    }

    public String getDetalhes() {
        return String.format(
                "=== PERSONAGEM ===\n" +
                        "ID: %s\n" +
                        "Nome: %s\n" +
                        "Ator: %s\n" +
                        "Serie/Filme: %s\n" +
                        "Categoria: %s\n" +
                        "Descricao: %s\n" +
                        "Favorito: %s",
                id, nome, ator, midia, categoria, descricao,
                favorito ? "SIM" : "NAO"
        );
    }
}