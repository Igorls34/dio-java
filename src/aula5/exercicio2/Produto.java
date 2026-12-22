package aula5.exercicio2;

public class Produto implements Tributavel {
    private final String nome;
    private final double valor;
    private final CategoriaProduto categoria;

    public Produto(String nome, double valor, CategoriaProduto categoria) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto não pode ficar vazio.");
        }
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException("O valor do produto deve ser positivo.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("A categoria do produto é obrigatória.");
        }
        this.nome = nome;
        this.valor = valor;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public CategoriaProduto getCategoria() {
        return categoria;
    }

    @Override
    public double calcularImposto() {
        return valor * categoria.getAliquota();
    }
}
