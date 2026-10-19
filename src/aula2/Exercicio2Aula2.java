package aula2;
import java.util.Scanner;

public class Exercicio2Aula2 {
    public static void main(String[] args) {
        // usuario insere sua altura e seu peso 
        // e o sistema calcula o imc da pessoa e 
        // exibe um resultado de acordo com a tabela 
        // de classificação
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua altura (em metros): ");
        double altura = scanner.nextDouble();
        System.out.println("Digite seu peso (em kg): ");
        double peso = scanner.nextDouble();
        double imc = peso / (altura * altura);
        System.out.println("Seu IMC é: " + imc);
        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc < 25) {
            System.out.println("Peso normal");
        } else if (imc < 30) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidade");
        }
    }
}
