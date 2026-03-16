package learnpath;

import java.util.Scanner;

class LearnerNode {

	int id;
	String name;
	LearnerNode next;

	LearnerNode(int id, String name) {
		this.id = id;
		this.name = name;
		this.next = null;
	}
}

public class LearnerHashing {

	LearnerNode table[] = new LearnerNode[10];

	int hash(int id) {
		return id % 10;
	}

	public void addLearner(Scanner sc) {

		System.out.print("Enter Learner ID -> ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Learner Name -> ");
		String name = sc.nextLine();

		int index = hash(id);

		LearnerNode newNode = new LearnerNode(id, name);

		if (table[index] == null) {

			table[index] = newNode;
			System.out.println("Learner " + name + " stored at index " + index);

		} else {

			System.out.println("Collision at index " + index + " ! Chaining...");

			LearnerNode temp = table[index];

			while (temp != null) {

				if (temp.id == id) {
					System.out.println("ID " + id + " already exists. Updating name.");
					temp.name = name;
					return;
				}

				if (temp.next == null)
					break;

				temp = temp.next;
			}

			temp.next = newNode;
			System.out.println("Learner " + name + " chained at index " + index);
		}
	}

	public void displayLearners() {

		System.out.println("Learners List:");
		System.out.println("─────────────────────────────────");

		for (int i = 0; i < 10; i++) {

			if (table[i] != null) {

				System.out.print("Index " + i + " -> ");

				LearnerNode temp = table[i];

				while (temp != null) {

					System.out.print("[" + temp.id + ": " + temp.name + "]");

					if (temp.next != null)
						System.out.print(" --> "); 

					temp = temp.next;
				}

				System.out.println();
			}
		}
	}

	public void searchLearner(Scanner sc) {

		System.out.print("Enter Learner ID to search -> ");
		int id = sc.nextInt();

		int index = hash(id);

		LearnerNode temp = table[index];

		while (temp != null) {

			if (temp.id == id) {
				System.out.println("Found -> " + temp.id + " : " + temp.name + " (at index " + index + ")");
				return;
			}

			temp = temp.next;
		}

		System.out.println("Learner ID " + id + " not found.");
	}

	// ─── DELETE LEARNER BY ID ──────────────────────────────────
	public void deleteLearner(Scanner sc) {

		System.out.print("Enter Learner ID to delete -> ");
		int id = sc.nextInt();

		int index = hash(id);

		LearnerNode temp = table[index];
		LearnerNode prev = null;

		while (temp != null) {

			if (temp.id == id) {

				if (prev == null)
					table[index] = temp.next; // removing head node
				else
					prev.next = temp.next; // bypass the node

				System.out.println("Learner ID " + id + " deleted.");
				return;
			}

			prev = temp;
			temp = temp.next;
		}

		System.out.println("Learner ID " + id + " not found.");
	}

	// ─── SORT LEARNERS (Bubble Sort per chain) ─────────────────
	public void sortLearners() {

		// Collect all nodes into a flat array for sorting
		LearnerNode arr[] = new LearnerNode[50];
		int count = 0;

		for (int i = 0; i < 10; i++) {

			LearnerNode temp = table[i];

			while (temp != null) {
				arr[count++] = temp;
				temp = temp.next;
			}
		}

		// Bubble sort by name across all collected nodes
		for (int i = 0; i < count - 1; i++) {

			for (int j = 0; j < count - 1 - i; j++) {

				if (arr[j].name.compareTo(arr[j + 1].name) > 0) {

					// Swap id and name (keep node references intact)
					int tempID = arr[j].id;
					String tempName = arr[j].name;

					arr[j].id = arr[j + 1].id;
					arr[j].name = arr[j + 1].name;

					arr[j + 1].id = tempID;
					arr[j + 1].name = tempName;
				}
			}
		}

		System.out.println("Learners Sorted Alphabetically:");

		for (int i = 0; i < count; i++)
			System.out.println(arr[i].id + " -> " + arr[i].name);
	}
}