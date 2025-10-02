package Biblioteca;

public class Livro extends ItemBiblioteca {
    private String isbn;
    private int anoPublicacao;

    public Livro(String titulo, String autor, String codigo, String isbn, int anoPublicacao) {
        super(titulo, autor, codigo); // Chama construtor da superclasse
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
    }

    // Getters específicos do Livro
    public String getIsbn() { return isbn; }
    public int getAnoPublicacao() { return anoPublicacao; }

    @Override
    public String toString() {
        String status = disponivel ? "DISPONÍVEL" : "EMPRESTADO";
        return String.format(" '%s' - %s | Código: %s | ISBN: %s | Ano: %d | %s",
                titulo, autor, codigo, isbn, anoPublicacao, status);
        }
    }