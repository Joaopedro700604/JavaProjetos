package CopaDoMundo;


public class Time {
    private String id;
    private String nome;
    private String pais;
    private String tecnico;
    private int pontos;
    private int jogos;
    private int vitorias;
    private int empates;
    private int derrotas;
    private int golsMarcados;
    private int golsSofridos;

    public Time(String id, String nome, String pais, String tecnico) {
        this.id = id;
        this.nome = nome;
        this.pais = pais;
        this.tecnico = tecnico;
        this.pontos = 0;
        this.jogos = 0;
        this.vitorias = 0;
        this.empates = 0;
        this.derrotas = 0;
        this.golsMarcados = 0;
        this.golsSofridos = 0;
    }

    public void registrarVitoria(int golsMarcados, int golsSofridos) {
        this.jogos++;
        this.vitorias++;
        this.pontos += 3;
        this.golsMarcados += golsMarcados;
        this.golsSofridos += golsSofridos;
    }

    public void registrarEmpate(int gols) {
        this.jogos++;
        this.empates++;
        this.pontos += 1;
        this.golsMarcados += gols;
        this.golsSofridos += gols;
    }

    public void registrarDerrota(int golsMarcados, int golsSofridos) {
        this.jogos++;
        this.derrotas++;
        this.golsMarcados += golsMarcados;
        this.golsSofridos += golsSofridos;
    }

    public int getSaldoGols() {
        return golsMarcados - golsSofridos;
    }

    // Getters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getPais() { return pais; }
    public String getTecnico() { return tecnico; }
    public int getPontos() { return pontos; }
    public int getJogos() { return jogos; }
    public int getVitorias() { return vitorias; }
    public int getEmpates() { return empates; }
    public int getDerrotas() { return derrotas; }
    public int getGolsMarcados() { return golsMarcados; }
    public int getGolsSofridos() { return golsSofridos; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) | Pts: %d | J: %d | V: %d | E: %d | D: %d | GP: %d | GC: %d | SG: %d",
                id, nome, pais, pontos, jogos, vitorias, empates, derrotas, golsMarcados, golsSofridos, getSaldoGols());
    }

    public String getInfoResumida() {
        return String.format("%s - %s", id, nome);
    }
}