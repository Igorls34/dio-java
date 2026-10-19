package aula1;
import java.util.Scanner;

public class Exercicio3Aula1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o tamanho do lado do retângulo:");
        double lado = scanner.nextDouble();
        System.out.println("Digite o tamanho da base do retângulo:");
        double base = scanner.nextDouble();
        double area = base * lado;
        System.out.println("A área do retângulo é: " + area);
    }
}

