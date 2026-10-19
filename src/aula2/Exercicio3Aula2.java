package aula2;
import java.util.Scanner;

public class Exercicio3Aula2 {
    /*
    usuario entra com um primeiro numero, depois um segundo maior que o primeiro
     e escolhe entre a opção par e impar, com isoo codigo deve informar todos os numeros
     pares ou impartesno intervalo entre o primeiro e o segundo numero, incluindo os numeros
     informados pelo usuario em ordem decrescente.
    */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int primeiroNumero = scanner.nextInt();

        System.out.print("Digite o segundo número (maior que o primeiro): ");
        int segundoNumero = scanner.nextInt();

        if (segundoNumero <= primeiroNumero) {
            System.out.println("O segundo número deve ser maior que o primeiro.");
            return;
        }

        System.out.print("Escolha a opção (par/impar): ");
        String opcao = scanner.next().toLowerCase();

        System.out.println("Números " + opcao + " entre " + primeiroNumero + " e " + segundoNumero + ":");
        for (int i = segundoNumero; i >= primeiroNumero; i--) {
            if (opcao.equals("par") && i % 2 == 0) {
                System.out.println(i);
            } else if (opcao.equals("impar") && i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}
