package aula4.exercicio1;

public class Ingresso {
    private final String nomeFilme;
    private final double valor;
    private final boolean dublado;

    public Ingresso(String nomeFilme, double valor, boolean dublado) {
        if (nomeFilme == null || nomeFilme.isBlank()) {
            throw new IllegalArgumentException("O nome do filme não pode ficar vazio.");
        }
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException("O valor do ingresso deve ser positivo.");
        }
        this.nomeFilme = nomeFilme;
        this.valor = valor;
        this.dublado = dublado;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public double getValor() {
        return valor;
    }

    public boolean isDublado() {
        return dublado;
    }

    public double getValorReal() {
        return valor;
    }
}
