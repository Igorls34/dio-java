package aula5.exercicio2;

import java.util.List;

public class Exercicio2Aula5 {

    public static void main(String[] args) {
        List<Produto> produtos = List.of(
                new Produto("Arroz", 25.00, CategoriaProduto.ALIMENTACAO),
                new Produto("Protetor solar", 50.00, CategoriaProduto.SAUDE_E_BEM_ESTAR),
                new Produto("Camiseta", 80.00, CategoriaProduto.VESTUARIO),
                new Produto("Livro", 40.00, CategoriaProduto.CULTURA));

        produtos.forEach(produto -> System.out.printf(
                "%s - imposto: R$ %.2f%n", produto.getNome(), produto.calcularImposto()));
    }
}
