package aula5.exercicio3;

public class Retangulo implements FormaGeometrica {
    private final double base;
    private final double altura;

    public Retangulo(double base, double altura) {
        if (!Double.isFinite(base) || base < 0 || !Double.isFinite(altura) || altura < 0) {
            throw new IllegalArgumentException("A base e a altura devem ser maiores ou iguais a zero.");
        }
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}
