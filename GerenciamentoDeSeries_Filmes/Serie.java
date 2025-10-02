package GerenciamentoDeSeries_Filmes;

public class Serie extends Midia {
    private int temporadas;
    private int episodiosPorTemporada;
    private String criador;

    public Serie(String id, String titulo, int ano, String genero,
                 int temporadas, int episodiosPorTemporada, String criador) {
        super(id, titulo, ano, genero);
        this.temporadas = temporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
        this.criador = criador;
    }

    public int getTotalEpisodios() {
        return temporadas * episodiosPorTemporada;
    }

    @Override
    public String getDetalhes() {
        return String.format(
                "=== SÉRIE ===\n" +
                        "ID: %s\n" +
                        "Título: %s\n" +
                        "Ano: %d\n" +
                        "Gênero: %s\n" +
                        "Temporadas: %d\n" +
                        "Episódios por temporada: %d\n" +
                        "Total de episódios: %d\n" +
                        "Criador: %s\n" +
                        "Avaliação: ★ %.1f/10\n" +
                        "Status: %s\n" +
                        "Personagens: %d",
                id, titulo, ano, genero, temporadas, episodiosPorTemporada,
                getTotalEpisodios(), criador, avaliacao,
                assistido ? "✅ Assistido" : "⏳ Não assistido",
                personagens.size()
        );
    }

    // Getters específicos
    public int getTemporadas() { return temporadas; }
    public int getEpisodiosPorTemporada() { return episodiosPorTemporada; }
    public String getCriador() { return criador; }

    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }
    public void setEpisodiosPorTemporada(int episodiosPorTemporada) { this.episodiosPorTemporada = episodiosPorTemporada; }
    public void setCriador(String criador) { this.criador = criador; }
}
