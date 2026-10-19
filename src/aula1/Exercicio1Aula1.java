package aula1;
import java.util.Scanner;

public class Exercicio1Aula1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o seu nome?");
        String nome = scanner.nextLine();
        System.out.println("Qual a sua idade?");
        int idade = scanner.nextInt();
        System.out.printf("Olá, %s! Você tem %d anos.%n", nome, idade);
    }
}
