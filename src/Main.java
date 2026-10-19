import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        File srcDir = new File("src");

        if (!srcDir.exists() || !srcDir.isDirectory()) {
            System.err.println("[Erro] Pasta 'src' não encontrada no diretório atual.");
            scanner.close();
            return;
        }

        while (true) {
            // Busca e ordena todas as pastas dentro de 'src' (ex: aula1, aula2, aula3...)
            File[] aulas = srcDir.listFiles(File::isDirectory);

            if (aulas == null || aulas.length == 0) {
                System.out.println("\nNenhum pacote de aula encontrado dentro da pasta 'src'.");
                break;
            }

            Arrays.sort(aulas, Comparator.comparing(File::getName));

            exibirBanner();
            System.out.println("=================================");
            System.out.println("        SELETOR DE AULAS         ");
            System.out.println("=================================");
            for (int i = 0; i < aulas.length; i++) {
                System.out.printf("%d - %s%n", i + 1, aulas[i].getName());
            }
            System.out.println("0 - Sair");
            System.out.print("Escolha uma aula: ");

            if (!scanner.hasNextInt()) {
                System.out.println("\n[Erro] Digite apenas números válidos!");
                scanner.nextLine();
                pausar(1000);
                continue;
            }

            int escolhaAula = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado

            if (escolhaAula == 0) {
                System.out.println("\nEncerrando o sistema. Até logo!");
                break;
            }

            if (escolhaAula < 1 || escolhaAula > aulas.length) {
                System.out.println("\nOpção inválida! Escolha entre 0 e " + aulas.length + ".");
                pausar(1000);
                continue;
            }

            File aulaSelecionada = aulas[escolhaAula - 1];
            menuExercicios(scanner, aulaSelecionada, args);
        }

        scanner.close();
    }

    private static void menuExercicios(Scanner scanner, File aulaDir, String[] args) {
        while (true) {
            // Busca e ordena todos os arquivos .java dentro da pasta da aula
            File[] exercicios = aulaDir.listFiles((dir, name) -> name.endsWith(".java"));

            if (exercicios == null || exercicios.length == 0) {
                System.out.println("\nNenhum exercício (.java) encontrado em " + aulaDir.getName() + ".");
                pausar(1000);
                break;
            }

            Arrays.sort(exercicios, Comparator.comparing(File::getName));

            System.out.println("\n=================================");
            System.out.printf("    EXERCÍCIOS: %s%n", aulaDir.getName().toUpperCase());
            System.out.println("=================================");
            for (int i = 0; i < exercicios.length; i++) {
                String nomeClasse = exercicios[i].getName().replace(".java", "");
                System.out.printf("%d - %s%n", i + 1, nomeClasse);
            }
            System.out.println("0 - Voltar ao menu de aulas");
            System.out.print("Escolha um exercício: ");

            if (!scanner.hasNextInt()) {
                System.out.println("\n[Erro] Digite apenas números válidos!");
                scanner.nextLine();
                pausar(1000);
                continue;
            }

            int escolhaExercicio = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado

            if (escolhaExercicio == 0) {
                break; // Volta para o menu de aulas
            }

            if (escolhaExercicio < 1 || escolhaExercicio > exercicios.length) {
                System.out.println("\nOpção inválida! Escolha entre 0 e " + exercicios.length + ".");
                pausar(1000);
                continue;
            }

            File exercicioSelecionado = exercicios[escolhaExercicio - 1];
            String nomeClasse = exercicioSelecionado.getName().replace(".java", "");
            String pacoteEClasse = aulaDir.getName() + "." + nomeClasse;

            System.out.println("\n---------------------------------");
            System.out.printf("Carregando %s", nomeClasse);
            simularCarregamento();

            executarClasse(pacoteEClasse, args);

            System.out.println("\n---------------------------------");
            pausar(1000);
            System.out.println("Retornando ao menu...");
            pausar(800);
        }
    }

    private static void executarClasse(String nomeCompletoClasse, String[] args) {
        try {
            Class<?> clazz = Class.forName(nomeCompletoClasse);
            Method mainMethod = clazz.getMethod("main", String[].class);
            mainMethod.invoke(null, (Object) args);
        } catch (ClassNotFoundException e) {
            System.err.println("\n[Erro] Classe não encontrada no bytecode: " + nomeCompletoClasse);
            System.out.println("Certifique-se de compilar o projeto.");
        } catch (NoSuchMethodException e) {
            System.err.println("\n[Aviso] A classe " + nomeCompletoClasse + " ainda não possui o método public static void main(String[] args).");
        } catch (InvocationTargetException e) {
            System.err.println("\n[Erro na execução do exercício]: " + e.getCause().getMessage());
            e.getCause().printStackTrace();
        } catch (Exception e) {
            System.err.println("\n[Erro inesperado ao executar]: " + e.getMessage());
        }
    }

    private static void pausar(int milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void simularCarregamento() {
        for (int i = 0; i < 3; i++) {
            pausar(300);
            System.out.print(".");
        }
        System.out.println("\n");
    }

    private static void exibirBanner() {
        System.out.println("""
        
         ██╗ ██████╗  ██████╗ ██████╗ ██████╗ ███████╗██╗   ██╗
         ██║██╔════╝ ██╔═══██╗██╔══██╗██╔══██╗██╔════╝██║   ██║
         ██║██║  ███╗██║   ██║██████╔╝██║  ██║█████╗  ██║   ██║
         ██║██║   ██║██║   ██║██╔══██╗██║  ██║██╔══╝  ╚██╗ ██╔╝
         ██║╚██████╔╝╚██████╔╝██║  ██║██████╔╝███████╗ ╚████╔╝ 
         ╚═╝ ╚═════╝  ╚═════╝ ╚═╝  ╚═╝╚═════╝ ╚══════╝  ╚═══╝ 
        """);
    }
}