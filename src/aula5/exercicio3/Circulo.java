package aula5.exercicio3;

public class Circulo implements FormaGeometrica {
    private static final double PI = Math.PI;

    private final double raio;

    public Circulo(double raio) {
        if (!Double.isFinite(raio) || raio < 0) {
            throw new IllegalArgumentException("O raio deve ser maior ou igual a zero.");
        }
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public double calcularArea() {
        return PI * raio * raio;
    }
}
