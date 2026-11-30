import java.util.ArrayList;

public class RecommendationEngine {

    public static void recommend(
            ArrayList<Task> tasks) {

        int assignments = 0;
        int study = 0;

        for (Task task : tasks) {

            if (!task.isCompleted()) {

                if (task.getCategory()
                        .equalsIgnoreCase(
                                "Assignment")) {

                    assignments++;
                }

                if (task.getCategory()
                        .equalsIgnoreCase(
                                "Study")) {

                    study++;
                }
            }
        }

        System.out.println();
        System.out.println(
                "===== Recommendation ====="
        );

        if (assignments >= 3) {

            System.out.println(
                    "Focus on assignments first."
            );

        } else if (study >= 3) {

            System.out.println(
                    "Schedule more study time."
            );

        } else {

            System.out.println(
                    "Your schedule looks balanced."
            );
        }
    }
}