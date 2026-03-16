package learnpath;

import java.util.Scanner;

class ActivityNode {

    String activity;
    ActivityNode next;
    ActivityNode prev;   // pointer to previous node
}

public class ActivityLinkedList {

    ActivityNode head = null;
    ActivityNode tail = null;

    public void addActivity(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter Activity -> ");
        String act = sc.nextLine();
        ActivityNode newNode = new ActivityNode();
        newNode.activity = act;
        newNode.next = null;
        newNode.prev = null;
        // if list is empty
        if (head == null) {
            head = newNode;
            tail = newNode;
        } 
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println(act + " activity stored");
    }

    // Forward Traversal
    public void showActivities() {
        ActivityNode temp = head;
        System.out.println("Activity List (Forward):");
        while (temp != null) {
            System.out.println(temp.activity);
            temp = temp.next;
        }
    }

    // Backward Traversal
    public void showActivitiesReverse() {
        ActivityNode temp = tail;
        System.out.println("Activity List (Reverse):");
        while (temp != null) {
            System.out.println(temp.activity);
            temp = temp.prev;
        }
    }
}