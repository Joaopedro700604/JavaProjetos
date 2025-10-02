package CopaDoMundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FaseMataMata {
    private String nome;
    private List<Partida> partidas;
    private List<Time> classificados;

    public FaseMataMata(String nome) {
        this.nome = nome;
        this.partidas = new ArrayList<>();
        this.classificados = new ArrayList<>();
    }

    public void adicionarPartida(Partida partida) {
        partidas.add(partida);
    }

    public void adicionarClassificado(Time time) {
        classificados.add(time);
    }

    public void gerarChaveamento() {
        partidas.clear();

        // Embaralhar os classificados para criar chaveamento aleatório
        Collections.shuffle(classificados);

        // Criar partidas
        for (int i = 0; i < classificados.size(); i += 2) {
            if (i + 1 < classificados.size()) {
                String idPartida = nome.replace(" ", "_") + "_" + (i/2 + 1);
                Partida partida = new Partida(idPartida, classificados.get(i), classificados.get(i + 1), nome);
                partidas.add(partida);
            }
        }
    }

    public List<Time> getVencedores() {
        List<Time> vencedores = new ArrayList<>();
        for (Partida partida : partidas) {
            if (partida.isRealizada() && partida.getVencedor() != null) {
                vencedores.add(partida.getVencedor());
            }
        }
        return vencedores;
    }

    // Getters
    public String getNome() { return nome; }
    public List<Partida> getPartidas() { return partidas; }
    public List<Time> getClassificados() { return classificados; }
}