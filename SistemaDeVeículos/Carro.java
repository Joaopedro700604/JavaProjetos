package SistemaDeVeículos;

public class Carro extends Veiculos{
    private int numeroPortas;
    private String tipoCombustivel;
    private int capacidadePassageiros;

    public Carro(String placa, String marca, String modelo, int ano, double valor,
                 int numeroPortas, String tipoCombustivel, int capacidadePassageiros) {
        super(placa, marca, modelo, ano, valor);
        this.numeroPortas = numeroPortas;
        this.tipoCombustivel = tipoCombustivel;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    @Override
    public double calcularIpva() {
        // IPVA para carros: 4% do valor para veículos com até 5 anos, 2% para mais antigos
        double aliquota = getIdade() <= 5 ? 0.04 : 0.02;
        return valor * aliquota;
    }

    @Override
    public String getTipo() {
        return "CARRO";
    }

    @Override
    public String getDetalhesEspecificos() {
        return String.format("(%d portas, %s, %d passageiros)", numeroPortas, tipoCombustivel, capacidadePassageiros);
    }

    // Getters específicos
    public int getNumeroPortas() { return numeroPortas; }
    public String getTipoCombustivel() { return tipoCombustivel; }
    public int getCapacidadePassageiros() { return capacidadePassageiros; }
}