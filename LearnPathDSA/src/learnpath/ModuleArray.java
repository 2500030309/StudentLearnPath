package learnpath;

import java.util.Scanner;

public class ModuleArray {

    String modules[] = new String[10];
    int count = 0;

    public void addModule(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Module Name -> ");
        modules[count++] = sc.nextLine();

        System.out.println("Module Added");
    }

    public void showModules() {

    	if(count!=0) {
        System.out.println("Module List:");
 
        for (int i = 0; i < count; i++)
            System.out.println("->"+ modules[i]);
    	}
    	else {
    		System.out.println("Module List:Empty...");
    	}
    }
}