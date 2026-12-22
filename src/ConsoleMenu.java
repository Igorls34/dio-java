import java.io.File;
import java.util.OptionalInt;
import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;

    public ConsoleMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showSourceDirectoryError() {
        System.err.println("[Erro] Pasta 'src' não encontrada no diretório atual.");
    }

    public void showNoLessonsMessage() {
        System.out.println("\nNenhum pacote de aula encontrado dentro da pasta 'src'.");
    }

    public void showNoExercisesMessage(String lessonName) {
        System.out.println("\nNenhum exercício (.java) encontrado em " + lessonName + ".");
        pause(1000);
    }

    public void showLessons(File[] lessons) {
        showBanner();
        System.out.println("=================================");
        System.out.println("        SELETOR DE AULAS         ");
        System.out.println("=================================");
        for (int i = 0; i < lessons.length; i++) {
            System.out.printf("%d - %s%n", i + 1, lessons[i].getName());
        }
        System.out.println("0 - Sair");
    }

    public void showExercises(File lesson, File[] exercises) {
        System.out.println("\n=================================");
        System.out.printf("    EXERCÍCIOS: %s%n", lesson.getName().toUpperCase());
        System.out.println("=================================");
        for (int i = 0; i < exercises.length; i++) {
            System.out.printf("%d - %s%n", i + 1, exerciseLabel(lesson, exercises[i]));
        }
        System.out.println("0 - Voltar ao menu de aulas");
    }

    public OptionalInt readOption(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextInt()) {
            if (!scanner.hasNextLine()) {
                return OptionalInt.of(0);
            }
            scanner.nextLine();
            System.out.println("\n[Erro] Digite apenas números válidos!");
            pause(1000);
            return OptionalInt.empty();
        }

        int option = scanner.nextInt();
        scanner.nextLine();
        return OptionalInt.of(option);
    }

    public void showInvalidOption(int maximumOption) {
        System.out.println("\nOpção inválida! Escolha entre 0 e " + maximumOption + ".");
        pause(1000);
    }

    public void showExitMessage() {
        System.out.println("\nEncerrando o sistema. Até logo!");
    }

    public void showLoading(File lesson, File exercise) {
        System.out.println("\n---------------------------------");
        System.out.printf("Carregando %s", exerciseLabel(lesson, exercise));
        for (int i = 0; i < 3; i++) {
            pause(300);
            System.out.print(".");
        }
        System.out.println("\n");
    }

    public void showReturnToMenu() {
        System.out.println("\n---------------------------------");
        pause(1000);
        System.out.println("Retornando ao menu...");
        pause(800);
    }

    private String exerciseLabel(File lesson, File exercise) {
        String relativePath = lesson.toPath().relativize(exercise.toPath()).toString();
        String label = relativePath.substring(0, relativePath.length() - ".java".length());
        return label.replace('\\', '/');
    }

    private void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void showBanner() {
        System.out.println("""

         ██╗ ██████╗  ██████╗ ██████╗ ██████╗ ███████╗██╗   ██╗
         ██║██╔════╝ ██╔═══██╗██╔══██╗██╔══██╗██╔════╝██║   ██║
         ██║██║  ███╗██║   ██║██████╔╝██║  ██║█████╗  ██║   ██║
         ██║██║   ██║██║   ██║██╔  ██║██║  ██║██╔══╝  ╚██╗ ██╔╝
         ██║╚██████╔╝╚██████╔╝██║  ██║██████╔╝███████╗ ╚████╔╝
         ╚═╝ ╚═════╝  ╚═════╝  ╚═╝  ╚═╝╚══════╝ ╚══════╝  ╚═══╝
        """);
    }
}
