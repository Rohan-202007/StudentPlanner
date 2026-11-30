import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks;

    public TaskManager() {

        tasks = DataStorage.loadTasks();

        System.out.println(
                "Loaded "
                + tasks.size()
                + " task(s)."
        );
    }

    public void addTask(
            String title,
            String category,
            String dueDate) {

        tasks.add(
                new Task(
                        title,
                        category,
                        dueDate
                )
        );
    }

    public void viewTasks() {

        if (tasks.isEmpty()) {

            System.out.println(
                    "No tasks found."
            );

            return;
        }

        for (int i = 0; i < tasks.size(); i++) {

            System.out.println(
                    (i + 1)
                    + ". "
                    + tasks.get(i)
            );
        }
    }

    public void completeTask(int index) {

        if (index >= 0 && index < tasks.size()) {

            tasks.get(index)
                    .markCompleted();

            System.out.println(
                    "Task completed."
            );

        } else {

            System.out.println(
                    "Invalid task number."
            );
        }
    }
    
    public void deleteTask(int index) {

        if (index >= 0 && index < tasks.size()) {

            System.out.println(
                    "Deleted: "
                    + tasks.get(index)
            );

            tasks.remove(index);

        } else {

            System.out.println(
                    "Invalid task number."
            );
        }
    }


    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void saveTasks() {
        DataStorage.saveTasks(tasks);
    }
}