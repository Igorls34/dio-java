package aula1;
import java.util.Scanner;

public class Exercicio2Aula1 {
    /**
     * recebe o tamanho dos lados de um quadrado e informa a area
     */ 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o tamanho do lado do quadrado:");
        double lado = scanner.nextDouble();
        double area = lado * lado;
        System.out.println("A área do quadrado é: " + area);
    }
}

