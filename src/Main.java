import java.io.File;
import java.io.IOException;
import java.util.OptionalInt;
import java.util.Scanner;

/**
 * <h1>Seletor interativo de aulas e exercícios</h1>
 *
 * <p>Coordena a interação entre o menu do console e o serviço responsável por localizar e
 * executar os exercícios.</p>
 *
 * @author IgorDEV
 * @version 1.0
 * @since 2026
 */
public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleMenu menu = new ConsoleMenu(scanner);
            ExerciseRunner exerciseRunner = new ExerciseRunner(new File("src"));

            if (!exerciseRunner.sourceDirectoryExists()) {
                menu.showSourceDirectoryError();
                return;
            }

            try {
                runApplication(menu, exerciseRunner, args);
            } catch (IOException e) {
                System.err.println("\n[Erro] Não foi possível ler os arquivos de aulas: " + e.getMessage());
            }
        }
    }

    private static void runApplication(ConsoleMenu menu, ExerciseRunner exerciseRunner, String[] args)
            throws IOException {
        while (true) {
            File[] lessons = exerciseRunner.listLessons();
            if (lessons.length == 0) {
                menu.showNoLessonsMessage();
                break;
            }

            menu.showLessons(lessons);
            OptionalInt lessonChoiceResult = menu.readOption("Escolha uma aula: ");
            if (lessonChoiceResult.isEmpty()) {
                continue;
            }
            int lessonChoice = lessonChoiceResult.getAsInt();

            if (lessonChoice == 0) {
                menu.showExitMessage();
                break;
            }

            if (!isValidOption(lessonChoice, lessons.length)) {
                menu.showInvalidOption(lessons.length);
                continue;
            }

            runExercisesMenu(menu, exerciseRunner, lessons[lessonChoice - 1], args);
        }
    }

    private static void runExercisesMenu(
            ConsoleMenu menu, ExerciseRunner exerciseRunner, File lesson, String[] args) throws IOException {
        while (true) {
            File[] exercises = exerciseRunner.listExercises(lesson);
            if (exercises.length == 0) {
                menu.showNoExercisesMessage(lesson.getName());
                break;
            }

            menu.showExercises(lesson, exercises);
            OptionalInt exerciseChoiceResult = menu.readOption("Escolha um exercício: ");
            if (exerciseChoiceResult.isEmpty()) {
                continue;
            }
            int exerciseChoice = exerciseChoiceResult.getAsInt();

            if (exerciseChoice == 0) {
                break;
            }

            if (!isValidOption(exerciseChoice, exercises.length)) {
                menu.showInvalidOption(exercises.length);
                continue;
            }

            File exercise = exercises[exerciseChoice - 1];
            menu.showLoading(lesson, exercise);
            exerciseRunner.run(lesson, exercise, args);
            menu.showReturnToMenu();
        }
    }

    private static boolean isValidOption(int option, int numberOfOptions) {
        return option >= 1 && option <= numberOfOptions;
    }
}
