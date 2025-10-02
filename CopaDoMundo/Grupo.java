package CopaDoMundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Grupo {
    private String nome;
    private List<Time> times;
    private List<Partida> partidas;

    public Grupo(String nome) {
        this.nome = nome;
        this.times = new ArrayList<>();
        this.partidas = new ArrayList<>();
    }

    public void adicionarTime(Time time) {
        times.add(time);
    }

    public void adicionarPartida(Partida partida) {
        partidas.add(partida);
    }

    public List<Time> getClassificacao() {
        // Ordenar times por: pontos, saldo de gols, gols marcados
        List<Time> classificacao = new ArrayList<>(times);
        Collections.sort(classificacao, (t1, t2) -> {
            // Comparar por pontos
            if (t2.getPontos() != t1.getPontos()) {
                return Integer.compare(t2.getPontos(), t1.getPontos());
            }
            // Comparar por saldo de gols
            if (t2.getSaldoGols() != t1.getSaldoGols()) {
                return Integer.compare(t2.getSaldoGols(), t1.getSaldoGols());
            }
            // Comparar por gols marcados
            return Integer.compare(t2.getGolsMarcados(), t1.getGolsMarcados());
        });
        return classificacao;
    }

    public List<Time> getClassificados(int quantidade) {
        List<Time> classificacao = getClassificacao();
        if (quantidade > classificacao.size()) {
            quantidade = classificacao.size();
        }
        return classificacao.subList(0, quantidade);
    }

    // Getters
    public String getNome() { return nome; }
    public List<Time> getTimes() { return times; }
    public List<Partida> getPartidas() { return partidas; }

    public void gerarPartidas() {
        // Gerar todas as partidas entre os times do grupo (todos contra todos)
        for (int i = 0; i < times.size(); i++) {
            for (int j = i + 1; j < times.size(); j++) {
                String idPartida = nome + "_" + times.get(i).getId() + "_vs_" + times.get(j).getId();
                Partida partida = new Partida(idPartida, times.get(i), times.get(j), "Fase de Grupos - " + nome);
                partidas.add(partida);
            }
        }
    }
}