package aula4.exercicio1;

/**
 * Ingresso para grupos: cobra por pessoa e concede 5% de desconto
 * quando há mais de três pessoas.
 */
public class IngressoFamilia extends Ingresso {
    private final int quantidadePessoas;

    public IngressoFamilia(String nomeFilme, double valor, boolean dublado, int quantidadePessoas) {
        // A classe base valida os dados do filme e do ingresso; aqui validamos o tamanho do grupo.
        super(nomeFilme, valor, dublado);
        if (quantidadePessoas <= 0) {
            throw new IllegalArgumentException("A quantidade de pessoas deve ser maior que zero.");
        }
        this.quantidadePessoas = quantidadePessoas;
    }

    public int getQuantidadePessoas() {
        return quantidadePessoas;
    }

    @Override
    public double getValorReal() {
        double valorTotal = getValor() * quantidadePessoas;
        // O desconto é aplicado ao total apenas para grupos a partir de quatro pessoas.
        return quantidadePessoas > 3 ? valorTotal * 0.95 : valorTotal;
    }
}
