package rvt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import static org.junit.Assert.assertEquals;

public class TodoListTest {
    @Rule
    public TemporaryFolder temp = new TemporaryFolder();

    @Test
    public void persistsTasksAndDeletesOnlyTheSelectedDuplicate() throws Exception {
        // The app opens todo.db relative to its working directory.
        var java = Path.of(System.getProperty("java.home"), "bin", "java");
        var classpath = System.getProperty("surefire.test.class.path",
                System.getProperty("java.class.path"));
        var check = new ProcessBuilder(java.toString(), "-Djava.awt.headless=true",
                "-cp", classpath, TodoListTest.class.getName(), temp.getRoot().getAbsolutePath())
                .directory(temp.getRoot())
                .inheritIO()
                .start();
        assertEquals("SQLite check failed", 0, check.waitFor());
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1 || !Files.isSameFile(Path.of("."), Path.of(args[0]))
                || Files.exists(Path.of("todo.db"))) {
            throw new IllegalStateException("Use mvn test to run this check in a fresh directory.");
        }

        var tasks = new TodoList();
        tasks.add("Review notes");
        tasks.add("Check tomorrow's schedule");
        tasks.add("Review notes");

        var reopened = new TodoList();
        assertEquals(List.of("Review notes", "Check tomorrow's schedule", "Review notes"),
                reopened.getTasks());
        reopened.remove(3);
        assertEquals(List.of("Review notes", "Check tomorrow's schedule"),
                new TodoList().getTasks());
    }
}
