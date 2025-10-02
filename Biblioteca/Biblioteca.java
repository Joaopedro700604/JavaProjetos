package Biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<ItemBiblioteca> itens;

    public Biblioteca() {
        itens = new ArrayList<>();
    }

    // Adicionar item (pode ser Livro ou outros itens futuros)
    public void adicionarItem(ItemBiblioteca item) {
        itens.add(item);
    }

    // Listar todos os itens
    public void listarItens() {
        if (itens.isEmpty()) {
            System.out.println("📚 A biblioteca está vazia!");
            return;
        }

        System.out.println("\n=== ITENS NA BIBLIOTECA ===");
        for (int i = 0; i < itens.size(); i++) {
            System.out.println(i + " - " + itens.get(i));
        }
    }

    // Emprestar item por índice
    public boolean emprestarItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            ItemBiblioteca item = itens.get(indice);
            if (item.isDisponivel()) {
                item.setDisponivel(false);
                return true;
            }
        }
        return false;
    }

    // Devolver item por índice
    public boolean devolverItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            ItemBiblioteca item = itens.get(indice);
            if (!item.isDisponivel()) {
                item.setDisponivel(true);
                return true;
            }
        }
        return false;
    }

    // Remover item por índice
    public boolean removerItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            itens.remove(indice);
            return true;
        }
        return false;
    }

    // Buscar por título
    public void buscarPorTitulo(String titulo) {
        boolean encontrou = false;
        for (int i = 0; i < itens.size(); i++) {
            ItemBiblioteca item = itens.get(i);
            if (item.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                System.out.println(i + " - " + item);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum item encontrado!");
        }
    }

    // Buscar por autor
    public void buscarPorAutor(String autor) {
        boolean encontrou = false;
        for (int i = 0; i < itens.size(); i++) {
            ItemBiblioteca item = itens.get(i);
            if (item.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                System.out.println(i + " - " + item);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum item encontrado!");
        }
    }

    // Verificar se código já existe
    public boolean codigoExiste(String codigo) {
        for (ItemBiblioteca item : itens) {
            if (item.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    // Getter para quantidade de itens
    public int getQuantidadeItens() {
        return itens.size();
    }

    // Método para buscar item por índice (útil para a Main)
    public ItemBiblioteca getItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            return itens.get(indice);
        }
        return null;
    }
}