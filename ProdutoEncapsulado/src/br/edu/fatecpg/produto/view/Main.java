package br.edu.fatecpg.produto.view;
import br.edu.fatecpg.produto.model.Produto;

public class Main {
    public static void main(String[] args) {

        Produto p = new Produto();

        p.setNome("Mouse");
        p.setPreco(100);
        p.setQuantidadeEstoque(10);

        p.setPreco(-50);
        p.setQuantidadeEstoque(-5);

        System.out.println("Nome: " + p.getNome());
        System.out.println("Preço: " + p.getPreco());
        System.out.println("Estoque: " + p.getQuantidadeEstoque());
    }
}