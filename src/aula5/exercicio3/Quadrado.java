package aula5.exercicio3;

public class Quadrado implements FormaGeometrica {
    private final double lado;

    public Quadrado(double lado) {
        if (!Double.isFinite(lado) || lado < 0) {
            throw new IllegalArgumentException("O lado deve ser maior ou igual a zero.");
        }
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
