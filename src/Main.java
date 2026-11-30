import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        TaskManager manager =
                new TaskManager();

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println(
                    "===== Student Planner =====");

            System.out.println(
                    "1. Add Task");
            System.out.println(
                    "2. View Tasks");
            System.out.println(
                    "3. Complete Task");
            System.out.println(
                "4. Delete Task");
            System.out.println(
                    "5. Check Progress");
            System.out.println(
                    "6. Get Recommendation");
            System.out.println(
                    "7. Exit");

            System.out.print(
                    "Choice: ");

            int choice =
                    Integer.parseInt(
                            scanner.nextLine());

            switch (choice) {

                case 1:

                    System.out.print(
                            "Task Name: ");

                    String title =
                            scanner.nextLine();

                    System.out.print(
                            "Category (Assignment/Study/Gym/Personal): ");

                    String category =
                            scanner.nextLine();

                    System.out.print(
                            "Due Date (YYYY-MM-DD): ");

                    String dueDate =
                            scanner.nextLine();

                    manager.addTask(
                            title,
                            category,
                            dueDate);

                    break;

                case 2:

                    manager.viewTasks();
                    break;

                case 3:

                    manager.viewTasks();

                    System.out.print(
                            "Task Number: ");

                    int num =
                            Integer.parseInt(
                                    scanner.nextLine());

                    manager.completeTask(
                            num - 1);

                    break;
                case 4:

                    manager.viewTasks();

                    System.out.print(
                            "Task Number To Delete: "
                    );

                    int deleteNum =
                            Integer.parseInt(
                                    scanner.nextLine()
                            );

                    manager.deleteTask(
                            deleteNum - 1
                    );

                    break;                        
                case 5:

                    ScheduleChecker.checkProgress(
                            manager.getTasks());

                    break;

                case 6:

                    RecommendationEngine.recommend(
                            manager.getTasks());

                    break;

                case 7:

                    manager.saveTasks();

                    running = false;

                    System.out.println(
                            "Goodbye.");

                    break;

                default:

                    System.out.println(
                            "Invalid choice.");
            }
        }

        scanner.close();
    }
}