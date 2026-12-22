package aula6.exercicio3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * <h1>Exercício 3 - Aula 6: Conversor Multi-formato (JSON, XML e YAML)</h1>
 *
 * <p>Recebe N campos informados no formato {@code NOME_CAMPO;VALOR;TIPO;},
 * converte cada valor para o tipo correspondente e gera a saída serializada
 * em JSON, XML e YAML.</p>
 */
public class Exercicio3Aula6 {

    public static class Campo {
        private final String nome;
        private final String valorOriginal;
        private final String tipo;

        public Campo(String nome, String valorOriginal, String tipo) {
            this.nome = nome.trim();
            this.valorOriginal = valorOriginal.trim();
            this.tipo = tipo.trim().toLowerCase();
        }

        public String getNome() {
            return nome;
        }

        public String getValorOriginal() {
            return valorOriginal;
        }

        public String getTipo() {
            return tipo;
        }

        public boolean isArray() {
            return tipo.startsWith("array");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Campo> campos = new ArrayList<>();

        System.out.println("==================================================");
        System.out.println("      CONVERSOR MULTI-FORMATO (JSON, XML, YAML)   ");
        System.out.println("==================================================");
        System.out.println("Padrão de entrada: NOME_CAMPO;VALOR;TIPO;");
        System.out.println("Tipos suportados:");
        System.out.println("- texto");
        System.out.println("- data (ex: 2026-11-08 ou 08/11/2026)");
        System.out.println("- data e hora (ex: 2026-11-08 18:30:00)");
        System.out.println("- inteiro");
        System.out.println("- flutuante / ponto flutuante / decimal");
        System.out.println("- booleano");
        System.out.println("- array (valores separados por vírgula no campo VALOR)");
        System.out.println("\nExemplos de entrada:");
        System.out.println("  nome;Lucas;texto;");
        System.out.println("  idade;28;inteiro;");
        System.out.println("  salario;3500.50;flutuante;");
        System.out.println("  ativo;true;booleano;");
        System.out.println("  aniversario;1998-05-12;data;");
        System.out.println("  hobbies;ler,correr,programar;array;");
        System.out.println("Digite 'FIM' ou deixe vazio quando terminar de adicionar campos.\n");

        int contador = 1;
        while (true) {
            System.out.print("Campo #" + contador + ": ");
            String linha = scanner.nextLine().trim();

            if (linha.equalsIgnoreCase("FIM") || linha.equalsIgnoreCase("SAIR") || linha.isEmpty()) {
                break;
            }

            // Remove ponto e vírgula final se existir
            if (linha.endsWith(";")) {
                linha = linha.substring(0, linha.length() - 1);
            }

            String[] partes = linha.split(";", -1);
            if (partes.length < 3) {
                System.out.println("  -> [Aviso] Entrada inválida! Use o formato: NOME;VALOR;TIPO; (Tente novamente)");
                continue;
            }

            String nome = partes[0].trim();
            String valor = partes[1].trim();
            String tipo = partes[2].trim();

            if (nome.isEmpty()) {
                System.out.println("  -> [Aviso] Nome do campo não pode ser vazio!");
                continue;
            }

            campos.add(new Campo(nome, valor, tipo));
            contador++;
        }

        if (campos.isEmpty()) {
            System.out.println("\nNenhum campo foi informado. Encerrando.");
            return;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println(">>> 1. FORMATO JSON <<<");
        System.out.println("=".repeat(50));
        System.out.println(gerarJson(campos));

        System.out.println("\n" + "=".repeat(50));
        System.out.println(">>> 2. FORMATO XML <<<");
        System.out.println("=".repeat(50));
        System.out.println(gerarXml(campos));

        System.out.println("\n" + "=".repeat(50));
        System.out.println(">>> 3. FORMATO YAML <<<");
        System.out.println("=".repeat(50));
        System.out.println(gerarYaml(campos));
    }

    // ==========================================
    // GERADOR DE JSON
    // ==========================================
    public static String gerarJson(List<Campo> campos) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        for (int i = 0; i < campos.size(); i++) {
            Campo c = campos.get(i);
            sb.append("  \"").append(c.getNome()).append("\": ");

            if (c.isArray()) {
                String[] itens = c.getValorOriginal().split(",");
                sb.append("[");
                for (int j = 0; j < itens.length; j++) {
                    String item = itens[j].trim();
                    sb.append(formatarValorJson(item, "texto"));
                    if (j < itens.length - 1) sb.append(", ");
                }
                sb.append("]");
            } else {
                sb.append(formatarValorJson(c.getValorOriginal(), c.getTipo()));
            }

            if (i < campos.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("}");
        return sb.toString();
    }

    private static String formatarValorJson(String valor, String tipo) {
        if (tipo.contains("int") || tipo.contains("inteiro")) {
            try {
                long num = Long.parseLong(valor.trim());
                return String.valueOf(num);
            } catch (Exception ignored) {}
        }

        if (tipo.contains("flut") || tipo.contains("float") || tipo.contains("double") || tipo.contains("decimal")) {
            try {
                double d = Double.parseDouble(valor.trim().replace(",", "."));
                return String.valueOf(d);
            } catch (Exception ignored) {}
        }

        if (tipo.contains("bool") || tipo.contains("boleano") || tipo.contains("booleano")) {
            boolean b = Boolean.parseBoolean(valor.trim());
            return String.valueOf(b);
        }

        // Texto, data, data e hora ficam entre aspas duplas escapadas
        return "\"" + escapeJson(valor) + "\"";
    }

    private static String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    // ==========================================
    // GERADOR DE XML
    // ==========================================
    public static String gerarXml(List<Campo> campos) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<registro>\n");

        for (Campo c : campos) {
            String tag = sanitizarTagXml(c.getNome());

            if (c.isArray()) {
                sb.append("  <").append(tag).append(" tipo=\"array\">\n");
                String[] itens = c.getValorOriginal().split(",");
                for (String item : itens) {
                    sb.append("    <item>").append(escapeXml(item.trim())).append("</item>\n");
                }
                sb.append("  </").append(tag).append(">\n");
            } else {
                sb.append("  <").append(tag).append(" tipo=\"").append(escapeXml(c.getTipo())).append("\">");
                sb.append(escapeXml(c.getValorOriginal()));
                sb.append("</").append(tag).append(">\n");
            }
        }

        sb.append("</registro>");
        return sb.toString();
    }

    private static String sanitizarTagXml(String nome) {
        // XML tags cannot have spaces or special chars
        String tag = nome.replaceAll("[^a-zA-Z0-9_-]", "_");
        if (tag.matches("^[^a-zA-Z_].*")) {
            tag = "_" + tag;
        }
        return tag;
    }

    private static String escapeXml(String s) {
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    // ==========================================
    // GERADOR DE YAML
    // ==========================================
    public static String gerarYaml(List<Campo> campos) {
        StringBuilder sb = new StringBuilder();
        sb.append("---\n");

        for (Campo c : campos) {
            sb.append(c.getNome()).append(": ");

            if (c.isArray()) {
                sb.append("\n");
                String[] itens = c.getValorOriginal().split(",");
                for (String item : itens) {
                    sb.append("  - ").append(formatarValorYaml(item.trim(), "texto")).append("\n");
                }
            } else {
                sb.append(formatarValorYaml(c.getValorOriginal(), c.getTipo())).append("\n");
            }
        }

        return sb.toString().trim();
    }

    private static String formatarValorYaml(String valor, String tipo) {
        if (tipo.contains("int") || tipo.contains("inteiro")) {
            try {
                return String.valueOf(Long.parseLong(valor.trim()));
            } catch (Exception ignored) {}
        }

        if (tipo.contains("flut") || tipo.contains("float") || tipo.contains("double") || tipo.contains("decimal")) {
            try {
                return String.valueOf(Double.parseDouble(valor.trim().replace(",", ".")));
            } catch (Exception ignored) {}
        }

        if (tipo.contains("bool") || tipo.contains("boleano") || tipo.contains("booleano")) {
            return String.valueOf(Boolean.parseBoolean(valor.trim()));
        }

        // Em YAML texto comum pode ir direto ou com aspas se contiver pontuação
        if (valor.contains(":") || valor.contains("#") || valor.startsWith("-") || valor.contains("\n")) {
            return "\"" + valor.replace("\"", "\\\"") + "\"";
        }

        return valor;
    }
}
