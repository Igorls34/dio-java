package aula4.exercicio2;

public class Atendente extends Usuario {
    private double valorEmCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }

    public double getValorEmCaixa() {
        return valorEmCaixa;
    }

    public void receberPagamento(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("O pagamento deve ser maior que zero.");
        }
        valorEmCaixa += valor;
    }

    public double fecharCaixa() {
        double totalRecebido = valorEmCaixa;
        valorEmCaixa = 0;
        return totalRecebido;
    }
}
