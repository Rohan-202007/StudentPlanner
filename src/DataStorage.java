import java.io.*;
import java.util.ArrayList;

public class DataStorage {

    private static final String FILE_NAME = "data/tasks.txt";

    public static void saveTasks(ArrayList<Task> tasks) {

        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {

            for (Task task : tasks) {

                writer.println(
                        task.getTitle() + ";"
                        + task.getCategory() + ";"
                        + task.getDueDate() + ";"
                        + task.isCompleted()
                );
            }

            System.out.println("Tasks saved.");

        } catch (Exception e) {

            System.out.println("Failed to save tasks.");
        }
    }

    public static ArrayList<Task> loadTasks() {

        ArrayList<Task> tasks =
                new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return tasks;
        }

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts =
                        line.split(";");

                Task task =
                        new Task(
                                parts[0],
                                parts[1],
                                parts[2]
                        );

                if (parts[3].equals("true")) {
                    task.markCompleted();
                }

                tasks.add(task);
            }

        } catch (Exception e) {

            System.out.println("Failed to load tasks.");
        }

        return tasks;
    }
}