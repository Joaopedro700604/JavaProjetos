package GerenciamentoDeSeries_Filmes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CatalogoService {
    private Map<String, Midia> midias;
    private Map<String, Personagem> personagens;

    public CatalogoService() {
        this.midias = new HashMap<>();
        this.personagens = new HashMap<>();
        carregarDadosExemplo();
    }

    private void carregarDadosExemplo() {
        // Criar mídias
        Filme filme1 = new Filme("F001", "Forrest Gump", 1994, "Drama", 142, "Robert Zemeckis");
        Filme filme2 = new Filme("F002", "O Poderoso Chefão", 1972, "Crime", 175, "Francis Ford Coppola");

        Serie serie1 = new Serie("S001", "Breaking Bad", 2008, "Drama", 5, 13, "Vince Gilligan");
        Serie serie2 = new Serie("S002", "Stranger Things", 2016, "Ficção Científica", 4, 8, "Irmãos Duffer");

        // Criar personagens
        Personagem p1 = new Personagem("P001", "Forrest Gump", "Tom Hanks", "Forrest Gump",
                "Homem simples com QI baixo que vive eventos históricos", "Protagonista");
        Personagem p2 = new Personagem("P002", "Walter White", "Bryan Cranston", "Breaking Bad",
                "Professor de química que se torna produtor de metanfetamina", "Protagonista");
        Personagem p3 = new Personagem("P003", "Jesse Pinkman", "Aaron Paul", "Breaking Bad",
                "Ex-aluno de Walter que se torna seu parceiro no crime", "Protagonista");
        Personagem p4 = new Personagem("P004", "Eleven", "Millie Bobby Brown", "Stranger Things",
                "Garota com poderes telecinéticos que escapa de um laboratório", "Protagonista");

        // Adicionar personagens às mídias
        filme1.adicionarPersonagem(p1);
        serie1.adicionarPersonagem(p2);
        serie1.adicionarPersonagem(p3);
        serie2.adicionarPersonagem(p4);

        // Marcar alguns como favoritos
        p2.marcarComoFavorito();
        p4.marcarComoFavorito();

        // Adicionar ao catálogo
        adicionarMidia(filme1);
        adicionarMidia(filme2);
        adicionarMidia(serie1);
        adicionarMidia(serie2);

        adicionarPersonagem(p1);
        adicionarPersonagem(p2);
        adicionarPersonagem(p3);
        adicionarPersonagem(p4);

        // Adicionar avaliações
        filme1.avaliar(8.8);
        filme2.avaliar(9.2);
        serie1.avaliar(9.5);
        serie2.avaliar(8.7);

        // Marcar alguns como assistidos
        filme1.marcarComoAssistido();
        serie1.marcarComoAssistido();
    }

    // Gerenciamento de Mídias
    public void adicionarMidia(Midia midia) {
        midias.put(midia.getId(), midia);
    }

    public Midia buscarMidia(String id) {
        return midias.get(id);
    }

    public List<Midia> listarTodasMidias() {
        return new ArrayList<>(midias.values());
    }

    public List<Filme> listarFilmes() {
        List<Filme> filmes = new ArrayList<>();
        for (Midia midia : midias.values()) {
            if (midia instanceof Filme) {
                filmes.add((Filme) midia);
            }
        }
        return filmes;
    }

    public List<Serie> listarSeries() {
        List<Serie> series = new ArrayList<>();
        for (Midia midia : midias.values()) {
            if (midia instanceof Serie) {
                series.add((Serie) midia);
            }
        }
        return series;
    }

    // Gerenciamento de Personagens
    public void adicionarPersonagem(Personagem personagem) {
        personagens.put(personagem.getId(), personagem);
    }

    public Personagem buscarPersonagem(String id) {
        return personagens.get(id);
    }

    public List<Personagem> listarPersonagens() {
        return new ArrayList<>(personagens.values());
    }

    public List<Personagem> listarPersonagensFavoritos() {
        List<Personagem> favoritos = new ArrayList<>();
        for (Personagem p : personagens.values()) {
            if (p.isFavorito()) {
                favoritos.add(p);
            }
        }
        return favoritos;
    }

    // Métodos utilitários
    public boolean marcarComoAssistido(String idMidia) {
        Midia midia = midias.get(idMidia);
        if (midia != null) {
            midia.marcarComoAssistido();
            return true;
        }
        return false;
    }

    public boolean avaliarMidia(String idMidia, double nota) {
        Midia midia = midias.get(idMidia);
        if (midia != null) {
            midia.avaliar(nota);
            return true;
        }
        return false;
    }

    public boolean marcarPersonagemFavorito(String idPersonagem) {
        Personagem personagem = personagens.get(idPersonagem);
        if (personagem != null) {
            personagem.marcarComoFavorito();
            return true;
        }
        return false;
    }

    public boolean desmarcarPersonagemFavorito(String idPersonagem) {
        Personagem personagem = personagens.get(idPersonagem);
        if (personagem != null) {
            personagem.desmarcarFavorito();
            return true;
        }
        return false;
    }

    public boolean adicionarPersonagemAMidia(String idPersonagem, String idMidia) {
        Personagem personagem = personagens.get(idPersonagem);
        Midia midia = midias.get(idMidia);
        if (personagem != null && midia != null) {
            midia.adicionarPersonagem(personagem);
            return true;
        }
        return false;
    }

    // Relatórios
    public int getQuantidadeMidias() {
        return midias.size();
    }

    public int getQuantidadeFilmes() {
        return listarFilmes().size();
    }

    public int getQuantidadeSeries() {
        return listarSeries().size();
    }

    public int getQuantidadePersonagens() {
        return personagens.size();
    }

    public int getQuantidadePersonagensFavoritos() {
        return listarPersonagensFavoritos().size();
    }

    public int getQuantidadeAssistidos() {
        int count = 0;
        for (Midia midia : midias.values()) {
            if (midia.isAssistido()) {
                count++;
            }
        }
        return count;
    }

    public Midia getMidiaMaisBemAvaliada() {
        Midia melhor = null;
        for (Midia midia : midias.values()) {
            if (melhor == null || midia.getAvaliacao() > melhor.getAvaliacao()) {
                melhor = midia;
            }
        }
        return melhor;
    }
}