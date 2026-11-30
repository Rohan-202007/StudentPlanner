public class Task {

    private String title;
    private String category;
    private String dueDate;
    private boolean completed;

    public Task(String title, String category, String dueDate) {
        this.title = title;
        this.category = category;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        return title + " | "
                + category
                + " | Due: "
                + dueDate
                + " | "
                + (completed ? "Completed" : "Incomplete");
    }
}