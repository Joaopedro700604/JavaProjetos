package Biblioteca;

public class  ItemBiblioteca  {
    protected String titulo;
    protected String autor;
    protected String codigo;
    protected boolean disponivel;

    public ItemBiblioteca(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponivel = true;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCodigo() { return codigo; }
    public boolean isDisponivel() { return disponivel; }

    // Setters
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        String status = disponivel ? " DISPONÍVEL" : "EMPRESTADO";
        return String.format("'%s' - %s | Código: %s | %s", titulo, autor, codigo, status);
    }
}