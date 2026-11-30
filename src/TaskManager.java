import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(String title, String category) {
        tasks.add(new Task(title, category));
    }

    public void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + tasks.get(i)
            );
        }
    }

    public void completeTask(int index) {

        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markCompleted();
            System.out.println("Task completed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }
}
