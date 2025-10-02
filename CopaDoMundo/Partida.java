package CopaDoMundo;

public class Partida {
    private String id;
    private Time timeCasa;
    private Time timeVisitante;
    private int golsTimeCasa;
    private int golsTimeVisitante;
    private boolean realizada;
    private String fase;

    public Partida(String id, Time timeCasa, Time timeVisitante, String fase) {
        this.id = id;
        this.timeCasa = timeCasa;
        this.timeVisitante = timeVisitante;
        this.golsTimeCasa = 0;
        this.golsTimeVisitante = 0;
        this.realizada = false;
        this.fase = fase;
    }

    public void registrarResultado(int golsCasa, int golsVisitante) {
        this.golsTimeCasa = golsCasa;
        this.golsTimeVisitante = golsVisitante;
        this.realizada = true;

        // Atualizar estatísticas dos times
        if (golsCasa > golsVisitante) {
            timeCasa.registrarVitoria(golsCasa, golsVisitante);
            timeVisitante.registrarDerrota(golsVisitante, golsCasa);
        } else if (golsVisitante > golsCasa) {
            timeVisitante.registrarVitoria(golsVisitante, golsCasa);
            timeCasa.registrarDerrota(golsCasa, golsVisitante);
        } else {
            timeCasa.registrarEmpate(golsCasa);
            timeVisitante.registrarEmpate(golsVisitante);
        }
    }

    public Time getVencedor() {
        if (!realizada) return null;

        if (golsTimeCasa > golsTimeVisitante) {
            return timeCasa;
        } else if (golsTimeVisitante > golsTimeCasa) {
            return timeVisitante;
        }
        return null; // Empate
    }

    public Time getPerdedor() {
        if (!realizada) return null;

        if (golsTimeCasa > golsTimeVisitante) {
            return timeVisitante;
        } else if (golsTimeVisitante > golsTimeCasa) {
            return timeCasa;
        }
        return null; // Empate
    }

    // Getters
    public String getId() { return id; }
    public Time getTimeCasa() { return timeCasa; }
    public Time getTimeVisitante() { return timeVisitante; }
    public int getGolsTimeCasa() { return golsTimeCasa; }
    public int getGolsTimeVisitante() { return golsTimeVisitante; }
    public boolean isRealizada() { return realizada; }
    public String getFase() { return fase; }

    @Override
    public String toString() {
        if (!realizada) {
            return String.format("%s [ %s vs %s ] - %s", id, timeCasa.getNome(), timeVisitante.getNome(), fase);
        }
        return String.format("%s [ %s %d x %d %s ] - %s",
                id, timeCasa.getNome(), golsTimeCasa, golsTimeVisitante, timeVisitante.getNome(), fase);
    }
}