package learnpath;

import java.util.Scanner;

public class StackQueueSystem {

    // STACK
    String stack[] = new String[10];
    int top = -1;

    // QUEUE
    String queue[] = new String[10];
    int front = -1, rear = -1;

    // CIRCULAR QUEUE
    int cqueue[] = new int[5];
    int cfront = -1, crear = -1;

    public void pushAction(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Action -> ");
        stack[++top] = sc.nextLine();

        System.out.println("Action Saved");
    }

    public void undoAction() {

        if (top == -1)
            System.out.println("Stack Empty");
        else
            System.out.println("Undo -> " + stack[top--]);
    }

    public void enqueueContent(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Content -> ");
        String val = sc.nextLine();

        if (rear == 9)
            System.out.println("Queue Full");
        else {

            if (front == -1)
                front = 0;

            queue[++rear] = val;

            System.out.println("Content Added");
        }
    }

    public void deliverContent() {

        if (front == -1 || front > rear)
            System.out.println("Queue Empty");
        else
            System.out.println("Delivered -> " + queue[front++]);
    }

    public void addAssessment(Scanner sc) {

        System.out.print("Enter Assessment ID -> ");
        int val = sc.nextInt();

        if ((crear + 1) % 5 == cfront) {

            System.out.println("Circular Queue Full");
            return;
        }

        if (cfront == -1)
            cfront = 0;

        crear = (crear + 1) % 5;

        cqueue[crear] = val;

        System.out.println("Assessment Scheduled");
    }

    public void showAssessments() {

        if (cfront == -1) {

            System.out.println("No Assessments");
            return;
        }

        int i = cfront;

        while (true) {

            System.out.println(cqueue[i]);

            if (i == crear)
                break;

            i = (i + 1) % 5;
        }
    }
}