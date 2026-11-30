import java.util.ArrayList;

public class ScheduleChecker {

    public static void checkProgress(ArrayList<Task> tasks) {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        int completed = 0;

        for (Task task : tasks) {

            if (task.isCompleted()) {
                completed++;
            }
        }

        double completionRate =
                (double) completed / tasks.size();

        System.out.println();
        System.out.println(
                "Progress: "
                        + completed
                        + "/"
                        + tasks.size()
                        + " tasks completed."
        );

        if (completionRate < 0.4) {

            System.out.println(
                    "Status: Behind Schedule"
            );
            
            System.out.println(
                    "Consider completing more tasks today."
            );

        } else if (completionRate < 0.8) {

            System.out.println(
                    "Status: On Track"
            );

        } else {

            System.out.println(
                    "Status: Excellent Progress"
            );
        }
    }
}