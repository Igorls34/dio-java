package aula6.exercicio2;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h1>Exercício 2 - Aula 6: Formatador e Validador de Telefones</h1>
 *
 * <p>Recebe entradas de telefone com ou sem formatação, detecta se é Fixo ou Celular
 * (com ou sem DDD), valida a quantidade de dígitos e corrige máscaras se necessário.</p>
 */
public class Exercicio2Aula6 {

    // Regex para validar se a entrada original já possui uma máscara estrita e correta
    private static final Pattern PADRAO_FIXO_SEM_DDD = Pattern.compile("^\\d{4}-\\d{4}$");
    private static final Pattern PADRAO_FIXO_COM_DDD = Pattern.compile("^\\(\\d{2}\\)\\d{4}-\\d{4}$");
    private static final Pattern PADRAO_CELULAR_SEM_DDD = Pattern.compile("^\\d{5}-\\d{4}$");
    private static final Pattern PADRAO_CELULAR_COM_DDD = Pattern.compile("^\\(\\d{2}\\)\\d{5}-\\d{4}$");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println("       FORMATADOR E VALIDADOR DE TELEFONES        ");
        System.out.println("==================================================");
        System.out.println("Formatos válidos:");
        System.out.println("- Telefone Fixo:  8 dígitos (xxxx-xxxx) ou 10 dígitos ((xx)xxxx-xxxx)");
        System.out.println("- Celular:        9 dígitos (xxxxx-xxxx) ou 11 dígitos ((xx)xxxxx-xxxx)");
        System.out.println("--------------------------------------------------");
        System.out.print("Digite o número/telefone a ser analisado: ");

        String entrada = scanner.nextLine().trim();

        if (entrada.isEmpty()) {
            System.out.println("[Erro] Nenhuma entrada informada!");
            return;
        }

        processarEntrada(entrada);
    }

    public static void processarEntrada(String entrada) {
        // Extrai apenas os dígitos numéricos
        String digitos = entrada.replaceAll("\\D", "");

        System.out.println("\n--- RESULTADO DA ANÁLISE ---");
        System.out.println("Entrada original: \"" + entrada + "\"");

        // 1. Verificar se a quantidade de dígitos é válida
        int qtdDigitos = digitos.length();
        if (qtdDigitos != 8 && qtdDigitos != 9 && qtdDigitos != 10 && qtdDigitos != 11) {
            System.out.println("Status: Número INVÁLIDO.");
            System.out.println("Motivo: Contém " + qtdDigitos + " dígitos. Apenas 8, 9, 10 ou 11 dígitos são aceitos.");
            return;
        }

        // 2. Determinar o tipo de dispositivo e a formatação padrão
        String tipoDispositivo;
        String numeroFormatado;

        switch (qtdDigitos) {
            case 8:
                tipoDispositivo = "Telefone Fixo (sem DDD)";
                numeroFormatado = formatarFixoSemDdd(digitos);
                break;
            case 10:
                tipoDispositivo = "Telefone Fixo (com DDD)";
                numeroFormatado = formatarFixoComDdd(digitos);
                break;
            case 9:
                tipoDispositivo = "Celular (sem DDD)";
                numeroFormatado = formatarCelularSemDdd(digitos);
                break;
            case 11:
                tipoDispositivo = "Celular (com DDD)";
                numeroFormatado = formatarCelularComDdd(digitos);
                break;
            default:
                tipoDispositivo = "Desconhecido";
                numeroFormatado = digitos;
        }

        // 3. Verificar o estado da máscara da entrada original
        boolean entradaApenasNumeros = entrada.matches("^\\d+$");
        boolean entradaMascaraCorreta = isMascaraCorreta(entrada);

        if (entradaMascaraCorreta) {
            System.out.println("Diagnóstico: O número já foi informado perfeitamente formatado.");
            System.out.println("Tipo de dispositivo: " + tipoDispositivo);
            System.out.println("Número mantido: " + entrada);
        } else if (entradaApenasNumeros) {
            System.out.println("Diagnóstico: Entrada composta apenas por números sem formatação.");
            System.out.println("Tipo de dispositivo: " + tipoDispositivo);
            System.out.println("Número formatado: " + numeroFormatado);
        } else {
            System.out.println("Diagnóstico: Entrada possuía máscara incorreta ou caracteres extras.");
            System.out.println("Tipo de dispositivo: " + tipoDispositivo);
            System.out.println("Máscara corrigida: " + numeroFormatado);
        }
    }

    private static boolean isMascaraCorreta(String entrada) {
        return PADRAO_FIXO_SEM_DDD.matcher(entrada).matches()
                || PADRAO_FIXO_COM_DDD.matcher(entrada).matches()
                || PADRAO_CELULAR_SEM_DDD.matcher(entrada).matches()
                || PADRAO_CELULAR_COM_DDD.matcher(entrada).matches();
    }

    // Formatações específicas
    private static String formatarFixoSemDdd(String d) {
        // xxxx-xxxx
        return d.substring(0, 4) + "-" + d.substring(4);
    }

    private static String formatarFixoComDdd(String d) {
        // (xx)xxxx-xxxx
        return "(" + d.substring(0, 2) + ")" + d.substring(2, 6) + "-" + d.substring(6);
    }

    private static String formatarCelularSemDdd(String d) {
        // xxxxx-xxxx
        return d.substring(0, 5) + "-" + d.substring(5);
    }

    private static String formatarCelularComDdd(String d) {
        // (xx)xxxxx-xxxx
        return "(" + d.substring(0, 2) + ")" + d.substring(2, 7) + "-" + d.substring(7);
    }
}
