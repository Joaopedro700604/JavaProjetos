package GerenciamentoDeSeries_Filmes;

public class Filme extends Midia {
    private int duracao; // em minutos
    private String diretor;

    public Filme(String id, String titulo, int ano, String genero, int duracao, String diretor) {
        super(id, titulo, ano, genero);
        this.duracao = duracao;
        this.diretor = diretor;
    }

    @Override
    public String getDetalhes() {
        return String.format(
                "=== FILME ===\n" +
                        "ID: %s\n" +
                        "Título: %s\n" +
                        "Ano: %d\n" +
                        "Gênero: %s\n" +
                        "Duração: %d min\n" +
                        "Diretor: %s\n" +
                        "Avaliação: ★ %.1f/10\n" +
                        "Status: %s\n" +
                        "Personagens: %d",
                id, titulo, ano, genero, duracao, diretor, avaliacao,
                assistido ? "✅ Assistido" : "⏳ Não assistido",
                personagens.size()
        );
    }

    // Getters específicos
    public int getDuracao() {
        return duracao;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
}