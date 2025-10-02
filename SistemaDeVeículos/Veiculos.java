package SistemaDeVeículos;

public abstract class Veiculos {
    protected String placa;
    protected String marca;
    protected String modelo;
    protected int ano;
    protected double valor;
    protected boolean disponivel;

    public Veiculos(String placa, String marca, String modelo, int ano, double valor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valor = valor;
        this.disponivel = true;
    }

    // Métodos abstratos que devem ser implementados pelas subclasses
    public abstract double calcularIpva();
    public abstract String getTipo();
    public abstract String getDetalhesEspecificos();

    // Métodos concretos (comuns a todos os veículos)
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public double getValor() { return valor; }
    public boolean isDisponivel() { return disponivel; }

    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    public void setValor(double valor) { this.valor = valor; }

    // Método para calcular idade do veículo
    public int getIdade() {
        return java.time.Year.now().getValue() - ano;
    }

    @Override
    public String toString() {
        String status = disponivel ? "DISPONIVEL" : "INDISPONIVEL";
        return String.format("%s: %s %s %s | Placa: %s | Ano: %d | Valor: R$ %.2f | IPVA: R$ %.2f | %s | %s",
                getTipo(), marca, modelo, getDetalhesEspecificos(), placa, ano, valor, calcularIpva(), status, getIdade() + " anos");
    }
}