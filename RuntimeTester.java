import java.util.ArrayList;
import java.util.LinkedList;

public class RuntimeTester {
    public static void runRuntimeMeasurement(ArrayList<GroceryItem> originalItems) {
        int[] sizes = {30, 300, 3000, 30000};
        String searchName = "rice";

        System.out.println("\n========== RUNTIME MEASUREMENT ==========");
        System.out.println("Operation tested: Search item by name");
        System.out.println("Search keyword  : " + searchName);
        System.out.println();

        System.out.printf("%-12s %-24s %-24s\n",
                "Input Size", "ArrayList Runtime (ms)", "LinkedList Runtime (ms)");
        System.out.println("--------------------------------------------------------------");

        for (int size : sizes) {
            ArrayList<GroceryItem> arrayData = makeArrayList(originalItems, size);
            LinkedList<GroceryItem> linkedData = makeLinkedList(originalItems, size);

            long arrayStart = System.nanoTime();
            searchArrayList(arrayData, searchName);
            long arrayEnd = System.nanoTime();

            long linkedStart = System.nanoTime();
            searchLinkedList(linkedData, searchName);
            long linkedEnd = System.nanoTime();

            double arrayRuntime = (arrayEnd - arrayStart) / 1000000.0;
            double linkedRuntime = (linkedEnd - linkedStart) / 1000000.0;

            System.out.printf("%-12d %-24.6f %-24.6f\n",
                    size, arrayRuntime, linkedRuntime);
        }

        System.out.println("\nNote: Runtime is measured in milliseconds.");
        System.out.println("Smaller runtime means faster performance.");

        System.out.println("\nConclusion:");
        System.out.println("ArrayList is the best data structure for this grocery search system.");
        System.out.println("Reason: The grocery data is mostly stored, displayed, and searched.");
        System.out.println("ArrayList is simple and usually faster for searching items.");
        System.out.println("LinkedList is better when many items are inserted or deleted in the middle.");
    }

    public static ArrayList<GroceryItem> makeArrayList(ArrayList<GroceryItem> originalItems, int size) {
        ArrayList<GroceryItem> newList = new ArrayList<GroceryItem>();

        for (int i = 0; i < size; i++) {
            GroceryItem item = originalItems.get(i % originalItems.size());
            newList.add(item);
        }

        return newList;
    }

    public static LinkedList<GroceryItem> makeLinkedList(ArrayList<GroceryItem> originalItems, int size) {
        LinkedList<GroceryItem> newList = new LinkedList<GroceryItem>();

        for (int i = 0; i < size; i++) {
            GroceryItem item = originalItems.get(i % originalItems.size());
            newList.add(item);
        }

        return newList;
    }

    public static ArrayList<GroceryItem> searchArrayList(ArrayList<GroceryItem> items, String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : items) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    public static ArrayList<GroceryItem> searchLinkedList(LinkedList<GroceryItem> items, String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : items) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }
}
