package learnpath;

import java.util.Scanner;

class Module {

    int id;
    String name;
    int priority;
}

public class PriorityRecommendation {

    Module heap[] = new Module[10];
    int size = 0;

    public void addRecommendation(Scanner sc) {

        Module m = new Module();

        System.out.print("Module ID -> ");
        m.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Module Name -> ");
        m.name = sc.nextLine();

        System.out.print("Priority -> ");
        m.priority = sc.nextInt();

        heap[size] = m;

        int i = size;
        size++;

        while (i > 0 && heap[(i - 1) / 2].priority < heap[i].priority) {

            Module temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;

            i = (i - 1) / 2;
        }

        System.out.println("Recommendation Added");
    }

    public void showRecommendations() {

        for (int i = 0; i < size; i++)
            System.out.println(heap[i].id + " -> " + heap[i].name + " Priority:" + heap[i].priority);
    }
}