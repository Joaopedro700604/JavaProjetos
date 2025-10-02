package SistemaDeVeículos;

public class Moto extends Veiculos {
    private int cilindradas;
    private String tipoPartida;

    public Moto(String placa, String marca, String modelo, int ano, double valor,
                int cilindradas, String tipoPartida) {
        super(placa, marca, modelo, ano, valor);
        this.cilindradas = cilindradas;
        this.tipoPartida = tipoPartida;
    }

    @Override
    public double calcularIpva() {
        // IPVA para motos: 2% do valor para todas as idades
        return valor * 0.02;
    }

    @Override
    public String getTipo() {
        return "MOTO";
    }

    @Override
    public String getDetalhesEspecificos() {
        return String.format("(%d cilindradas, partida %s)", cilindradas, tipoPartida);
    }

    // Getters específicos
    public int getCilindradas() { return cilindradas; }
    public String getTipoPartida() { return tipoPartida; }
}