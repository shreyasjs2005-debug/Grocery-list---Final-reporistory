import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        GroceryManager manager = new GroceryManager();
        manager.loadItems();

        System.out.println("==========================================");
        System.out.println("        GROCERY ITEM SEARCH SYSTEM        ");
        System.out.println("==========================================");
        System.out.println("Primary Data Structure    : ArrayList");
        System.out.println("Alternative Data Structure: LinkedList");

        int choice = 0;

        while (choice != 5) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Search using ArrayList");
            System.out.println("2. Search using LinkedList");
            System.out.println("3. Display all grocery items");
            System.out.println("4. Runtime measurement");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter item name to search: ");
                String searchName = input.nextLine();

                long startTime = System.nanoTime();
                ArrayList<GroceryItem> results = manager.searchArrayList(searchName);
                long endTime = System.nanoTime();

                double runtimeMs = (endTime - startTime) / 1000000.0;
                manager.showResults(results, searchName, "ArrayList", runtimeMs);

            } else if (choice == 2) {
                System.out.print("Enter item name to search: ");
                String searchName = input.nextLine();

                long startTime = System.nanoTime();
                ArrayList<GroceryItem> results = manager.searchLinkedList(searchName);
                long endTime = System.nanoTime();

                double runtimeMs = (endTime - startTime) / 1000000.0;
                manager.showResults(results, searchName, "LinkedList", runtimeMs);

            } else if (choice == 3) {
                manager.displayAllItems();

            } else if (choice == 4) {
                RuntimeTester.runRuntimeMeasurement(manager.getArrayListItems());

            } else if (choice == 5) {
                System.out.println("Thank you for using the Grocery Item Search System.");

            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
    }
}
