package aula5.exercicio3;

import java.util.List;

public class Exercicio3Aula5 {

    public static void main(String[] args) {
        List<FormaGeometrica> formas = List.of(
                new Quadrado(4),
                new Retangulo(5, 3),
                new Circulo(2));

        formas.forEach(forma -> System.out.printf("Área: %.2f%n", forma.calcularArea()));
    }
}
