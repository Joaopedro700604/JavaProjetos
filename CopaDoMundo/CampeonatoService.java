package CopaDoMundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class CampeonatoService {
    private List<Time> times;
    private List<Grupo> grupos;
    private FaseMataMata oitavas;
    private FaseMataMata quartas;
    private FaseMataMata semi;
    private Partida finalPartida;
    private Time campeao;

    public CampeonatoService() {
        this.times = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.oitavas = new FaseMataMata("Oitavas de Final");
        this.quartas = new FaseMataMata("Quartas de Final");
        this.semi = new FaseMataMata("Semifinal");
        this.finalPartida = null;
        this.campeao = null;
        carregarDadosExemplo();
    }

    private void carregarDadosExemplo() {
        // Criar times de exemplo
        String[][] dadosTimes = {
                {"T001", "Brasil", "Brasil", "Tite"},
                {"T002", "Argentina", "Argentina", "Scaloni"},
                {"T003", "Alemanha", "Alemanha", "Flick"},
                {"T004", "Franca", "Franca", "Deschamps"},
                {"T005", "Espanha", "Espanha", "Luis Enrique"},
                {"T006", "Portugal", "Portugal", "Santos"},
                {"T007", "Italia", "Italia", "Mancini"},
                {"T008", "Holanda", "Holanda", "van Gaal"},
                {"T009", "Inglaterra", "Inglaterra", "Southgate"},
                {"T010", "Belgica", "Belgica", "Martinez"},
                {"T011", "Croacia", "Croacia", "Dalic"},
                {"T012", "Mexico", "Mexico", "Martino"},
                {"T013", "Uruguai", "Uruguai", "Alonso"},
                {"T014", "Senegal", "Senegal", "Cisse"},
                {"T015", "Japao", "Japao", "Moriyasu"},
                {"T016", "Coreia do Sul", "Coreia do Sul", "Bento"}
        };

        for (String[] dados : dadosTimes) {
            Time time = new Time(dados[0], dados[1], dados[2], dados[3]);
            times.add(time);
        }

        // Criar grupos
        String[] nomesGrupos = {"A", "B", "C", "D"};
        for (String nomeGrupo : nomesGrupos) {
            grupos.add(new Grupo(nomeGrupo));
        }

        // Distribuir times nos grupos
        int timeIndex = 0;
        for (Grupo grupo : grupos) {
            for (int i = 0; i < 4; i++) {
                if (timeIndex < times.size()) {
                    grupo.adicionarTime(times.get(timeIndex));
                    timeIndex++;
                }
            }
            grupo.gerarPartidas();
        }
    }

    // Gerenciamento de Times
    public List<Time> listarTimes() {
        return new ArrayList<>(times);
    }

    public Time buscarTime(String id) {
        for (Time time : times) {
            if (time.getId().equals(id)) {
                return time;
            }
        }
        return null;
    }

    // Gerenciamento de Grupos
    public List<Grupo> listarGrupos() {
        return new ArrayList<>(grupos);
    }

    public Grupo buscarGrupo(String nome) {
        for (Grupo grupo : grupos) {
            if (grupo.getNome().equals(nome)) {
                return grupo;
            }
        }
        return null;
    }

    // Simulação de partidas
    public void simularPartida(Partida partida) {
        Random random = new Random();
        int golsCasa = random.nextInt(5); // 0-4 gols
        int golsVisitante = random.nextInt(5); // 0-4 gols
        partida.registrarResultado(golsCasa, golsVisitante);
    }

    public void simularTodasPartidasGrupos() {
        for (Grupo grupo : grupos) {
            for (Partida partida : grupo.getPartidas()) {
                if (!partida.isRealizada()) {
                    simularPartida(partida);
                }
            }
        }
    }

    // Fase de grupos
    public List<Time> getClassificadosFaseGrupos() {
        List<Time> classificados = new ArrayList<>();
        for (Grupo grupo : grupos) {
            classificados.addAll(grupo.getClassificados(2)); // 2 melhores de cada grupo
        }
        return classificados;
    }

    // Fases mata-mata
    public void avancarParaOitavas() {
        oitavas.getClassificados().clear();
        oitavas.getClassificados().addAll(getClassificadosFaseGrupos());
        oitavas.gerarChaveamento();
    }

    public void avancarParaQuartas() {
        quartas.getClassificados().clear();
        quartas.getClassificados().addAll(oitavas.getVencedores());
        quartas.gerarChaveamento();
    }

    public void avancarParaSemi() {
        semi.getClassificados().clear();
        semi.getClassificados().addAll(quartas.getVencedores());
        semi.gerarChaveamento();
    }

    public void avancarParaFinal() {
        List<Time> finalistas = semi.getVencedores();
        if (finalistas.size() == 2) {
            finalPartida = new Partida("FINAL", finalistas.get(0), finalistas.get(1), "Final");
        }
    }

    public void simularFinal() {
        if (finalPartida != null && !finalPartida.isRealizada()) {
            simularPartida(finalPartida);
            if (finalPartida.getVencedor() != null) {
                campeao = finalPartida.getVencedor();
            }
        }
    }

    // Simulação completa do campeonato
    public void simularCampeonatoCompleto() {
        // Fase de grupos
        simularTodasPartidasGrupos();

        // Oitavas
        avancarParaOitavas();
        for (Partida partida : oitavas.getPartidas()) {
            simularPartida(partida);
        }

        // Quartas
        avancarParaQuartas();
        for (Partida partida : quartas.getPartidas()) {
            simularPartida(partida);
        }

        // Semi
        avancarParaSemi();
        for (Partida partida : semi.getPartidas()) {
            simularPartida(partida);
        }

        // Final
        avancarParaFinal();
        simularFinal();
    }

    // Getters para as fases
    public FaseMataMata getOitavas() { return oitavas; }
    public FaseMataMata getQuartas() { return quartas; }
    public FaseMataMata getSemi() { return semi; }
    public Partida getFinalPartida() { return finalPartida; }
    public Time getCampeao() { return campeao; }

    // Relatórios
    public List<Time> getArtilharia() {
        List<Time> timesOrdenados = new ArrayList<>(times);
        Collections.sort(timesOrdenados, (t1, t2) ->
                Integer.compare(t2.getGolsMarcados(), t1.getGolsMarcados()));
        return timesOrdenados;
    }
}
