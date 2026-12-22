package aula4.exercicio2;

public class Vendedor extends Usuario {
    private int quantidadeVendas;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }

    public int getQuantidadeVendas() {
        return quantidadeVendas;
    }

    public int realizarVenda() {
        return ++quantidadeVendas;
    }

    public int consultarVendas() {
        return quantidadeVendas;
    }
}
