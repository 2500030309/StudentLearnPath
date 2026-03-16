package learnpath;

import java.util.Scanner;

public class LearnPathMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LearnerHashing learner = new LearnerHashing();
        ModuleArray module = new ModuleArray();
        ActivityLinkedList activity = new ActivityLinkedList();
        StackQueueSystem sq = new StackQueueSystem();
        PriorityRecommendation rec = new PriorityRecommendation();

        while (true) {

            System.out.println("\n------------------------------");
            System.out.println("      LEARNPATH SYSTEM");
            System.out.println("-------------------------------");

            System.out.println("1  -> Add Learner");
            System.out.println("2  -> Show Learners");
            System.out.println("3  -> Add Module");
            System.out.println("4  -> Show Modules");
            System.out.println("5  -> Add Activity");
            System.out.println("6  -> Show Activities(Normal Order)");
            System.out.println("7  -> Save Action (Stack)");
            System.out.println("8  -> Undo Action");
            System.out.println("9  -> Add Content");
            System.out.println("10 -> Deliver Content");
            System.out.println("11 -> Schedule Assessment");
            System.out.println("12 -> Show Assessments");
            System.out.println("13 -> Add Recommendation");
            System.out.println("14 -> Show Recommendations");
            System.out.println("15 -> Sort Learners");
            System.out.println("16  -> Show Activities(Reverse Order)");
            System.out.println("0  -> Exit");

            System.out.print("Enter your choice -> ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1: learner.addLearner(sc); break;
                case 2: learner.displayLearners(); break;
                case 3: module.addModule(sc); break;
                case 4: module.showModules(); break;
                case 5: activity.addActivity(sc); break;
                case 6: activity.showActivities(); break;
                case 7: sq.pushAction(sc); break;
                case 8: sq.undoAction(); break;
                case 9: sq.enqueueContent(sc); break;
                case 10: sq.deliverContent(); break;
                case 11: sq.addAssessment(sc); break;
                case 12: sq.showAssessments(); break;
                case 13: rec.addRecommendation(sc); break;
                case 14: rec.showRecommendations(); break;
                case 15: learner.sortLearners(); break;
                case 16: activity.showActivitiesReverse(); break;
                case 0: System.exit(0);
            }
        }
    }
}