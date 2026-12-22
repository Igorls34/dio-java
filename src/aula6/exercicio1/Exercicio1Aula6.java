package aula6.exercicio1;

import java.util.Arrays;
import java.util.Scanner;

/**
 * <h1>Exercício 1 - Aula 6: Calculadora com Múltiplos Números</h1>
 *
 * <p>O usuário informa todos os números separados por vírgula em uma única entrada,
 * escolhe a operação (+ ou -) e o sistema calcula e detalha o resultado.</p>
 */
public class Exercicio1Aula6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println("       CALCULADORA DE SOMA E SUBTRAÇÃO           ");
        System.out.println("==================================================");
        System.out.println("Informe todos os números separados por vírgula.");
        System.out.println("Exemplo: 10, 5, 2.5, 3\n");

        System.out.print("Digite os números: ");
        String entrada = scanner.nextLine().trim();

        if (entrada.isEmpty()) {
            System.out.println("[Erro] Nenhum número foi informado!");
            return;
        }

        // Divide os números pela vírgula
        String[] partes = entrada.split(",");
        double[] numeros = new double[partes.length];

        try {
            for (int i = 0; i < partes.length; i++) {
                // Suporta tanto ponto quanto vírgula decimal caso digitado com espaço
                numeros[i] = Double.parseDouble(partes[i].trim().replace(" ", ""));
            }
        } catch (NumberFormatException e) {
            System.out.println("[Erro] Entrada contém valores não numéricos inválidos!");
            return;
        }

        if (numeros.length == 0) {
            System.out.println("[Erro] Nenhum número válido foi encontrado.");
            return;
        }

        System.out.println("\nNúmeros identificados: " + Arrays.toString(numeros));
        System.out.println("\nEscolha a operação desejada:");
        System.out.println("1 - Soma (+)");
        System.out.println("2 - Subtração (-)");
        System.out.print("Opção: ");

        String opcao = scanner.nextLine().trim();

        switch (opcao) {
            case "1":
            case "+":
                calcularSoma(numeros);
                break;
            case "2":
            case "-":
                calcularSubtracao(numeros);
                break;
            default:
                System.out.println("[Erro] Opção de operação inválida!");
        }
    }

    public static void calcularSoma(double[] numeros) {
        double total = 0;
        StringBuilder expressao = new StringBuilder();

        for (int i = 0; i < numeros.length; i++) {
            total += numeros[i];
            expressao.append(formatarNumero(numeros[i]));
            if (i < numeros.length - 1) {
                expressao.append(" + ");
            }
        }

        System.out.println("\n--- RESULTADO DA SOMA ---");
        System.out.println(expressao + " = " + formatarNumero(total));
    }

    public static void calcularSubtracao(double[] numeros) {
        // Na subtração sequencial, começa do primeiro número e subtrai os demais:
        // Ex: 10, 3, 2 -> 10 - 3 - 2 = 5
        double total = numeros[0];
        StringBuilder expressao = new StringBuilder(formatarNumero(numeros[0]));

        for (int i = 1; i < numeros.length; i++) {
            total -= numeros[i];
            expressao.append(" - ").append(formatarNumero(numeros[i]));
        }

        System.out.println("\n--- RESULTADO DA SUBTRAÇÃO ---");
        System.out.println(expressao + " = " + formatarNumero(total));
    }

    private static String formatarNumero(double num) {
        if (num == (long) num) {
            return String.format("%d", (long) num);
        }
        return String.format("%.2f", num);
    }
}
