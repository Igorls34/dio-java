import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ExerciseRunner {
    private final File sourceDirectory;

    public ExerciseRunner(File sourceDirectory) {
        this.sourceDirectory = sourceDirectory;
    }

    public boolean sourceDirectoryExists() {
        return sourceDirectory.exists() && sourceDirectory.isDirectory();
    }

    public File[] listLessons() throws IOException {
        File[] lessons = sourceDirectory.listFiles(File::isDirectory);
        if (lessons == null) {
            throw new IOException("não foi possível listar a pasta '" + sourceDirectory.getPath() + "'.");
        }
        Arrays.sort(lessons, Comparator.comparing(File::getName));
        return lessons;
    }

    public File[] listExercises(File lesson) throws IOException {
        try (Stream<Path> paths = Files.walk(lesson.toPath())) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        String name = path.getFileName().toString();
                        return name.startsWith("Exercicio") && name.endsWith(".java");
                    })
                    .map(Path::toFile)
                    .sorted(Comparator.comparing(
                            exercise -> lesson.toPath().relativize(exercise.toPath()).toString()))
                    .toArray(File[]::new);
        }
    }

    public void run(File lesson, File exercise, String[] args) {
        String fullyQualifiedClassName = className(exercise);
        try {
            Class<?> exerciseClass = Class.forName(fullyQualifiedClassName);
            Method mainMethod = exerciseClass.getMethod("main", String[].class);
            mainMethod.invoke(null, (Object) args);
        } catch (ClassNotFoundException e) {
            System.err.println("\n[Erro] Classe não encontrada no bytecode: " + fullyQualifiedClassName);
            System.out.println("Certifique-se de compilar o projeto.");
        } catch (NoSuchMethodException e) {
            System.err.println("\n[Aviso] A classe " + fullyQualifiedClassName
                    + " ainda não possui o método public static void main(String[] args).");
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            System.err.println("\n[Erro na execução do exercício]: "
                    + (cause == null ? e.getMessage() : cause.getMessage()));
            (cause == null ? e : cause).printStackTrace();
        } catch (IllegalAccessException e) {
            System.err.println("\n[Erro] Não foi possível acessar o método main de "
                    + fullyQualifiedClassName + ": " + e.getMessage());
        }
    }

    private String className(File exercise) {
        String relativePath = sourceDirectory.toPath().relativize(exercise.toPath()).toString();
        String className = relativePath.substring(0, relativePath.length() - ".java".length());
        return className.replace('\\', '.').replace('/', '.');
    }
}
