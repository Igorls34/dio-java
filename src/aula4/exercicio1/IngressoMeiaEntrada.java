package aula4.exercicio1;

public class IngressoMeiaEntrada extends Ingresso {

    public IngressoMeiaEntrada(String nomeFilme, double valor, boolean dublado) {
        super(nomeFilme, valor, dublado);
    }

    @Override
    public double getValorReal() {
        return getValor() / 2;
    }
}
