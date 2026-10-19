package aula2;

import java.util.Scanner;

public class Exercicio4Aula2 {
    /*
    Escreva um código onde o usuário informa um número inicial,
    posteriormente irá informar outros N números, a execução do
    código irá continuar até que o número informado dividido pelo 
    primeiro número tenha resto diferente de 0 na divisão, números 
    menores que o primeiro número devem ser ignorados
    */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número inicial: ");
        int numeroInicial = scanner.nextInt();

        while (true) {
            System.out.print("Digite outro número: ");
            int outroNumero = scanner.nextInt();

            // 1. Números menores que o primeiro são ignorados (o loop pula para a próxima iteração)
            if (outroNumero < numeroInicial) {
                System.out.println("-> Número menor que o inicial (" + numeroInicial + "). Ignorado!\n");
                continue; 
            }

            // 2. Se o resto da divisão for diferente de 0, encerra a execução
            if (outroNumero % numeroInicial != 0) {
                System.out.println("-> O número " + outroNumero + " dividido por " + numeroInicial + " tem resto diferente de 0.");
                System.out.println("Encerrando a execução!");
                break;
            }

            // 3. Se passou pelas duas condições acima, significa que é divisível
            System.out.println("-> O número " + outroNumero + " é divisível por " + numeroInicial + ".\n");
        }
    }
}