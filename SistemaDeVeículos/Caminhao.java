package SistemaDeVeículos;

public class Caminhao extends Veiculos {
    private double capacidadeCarga;
    private int numeroEixos;
    private String tipoCarroceria;

    public Caminhao(String placa, String marca, String modelo, int ano, double valor,
                    double capacidadeCarga, int numeroEixos, String tipoCarroceria) {
        super(placa, marca, modelo, ano, valor);
        this.capacidadeCarga = capacidadeCarga;
        this.numeroEixos = numeroEixos;
        this.tipoCarroceria = tipoCarroceria;
    }

    @Override
    public double calcularIpva() {
        // IPVA para caminhões: 1.5% do valor + adicional por eixo
        double ipvaBase = valor * 0.015;
        double adicionalEixos = numeroEixos * 100.0;
        return ipvaBase + adicionalEixos;
    }

    @Override
    public String getTipo() {
        return "CAMINHAO";
    }

    @Override
    public String getDetalhesEspecificos() {
        return String.format("(%.1f ton, %d eixos, %s)", capacidadeCarga, numeroEixos, tipoCarroceria);
    }

    // Getters específicos
    public double getCapacidadeCarga() { return capacidadeCarga; }
    public int getNumeroEixos() { return numeroEixos; }
    public String getTipoCarroceria() { return tipoCarroceria; }
}