import java.util.ArrayList;
import java.util.LinkedList;

public class GroceryManager {
    private ArrayList<GroceryItem> arrayListItems;
    private LinkedList<GroceryItem> linkedListItems;

    public GroceryManager() {
        arrayListItems = new ArrayList<GroceryItem>();
        linkedListItems = new LinkedList<GroceryItem>();
    }

    public void loadItems() {
        addItem(new GroceryItem("Rice", "02-Apr-2026", 40, 21250, "10-Apr-2026", 24438, 12));
        addItem(new GroceryItem("Salt", "02-Apr-2026", 15, 25000, "18-Apr-2026", 28750, 4));
        addItem(new GroceryItem("Toothpaste", "02-Apr-2026", 20, 32000, "14-Apr-2026", 36800, 6));
        addItem(new GroceryItem("Chocolate", "02-Apr-2026", 25, 45000, "13-Apr-2026", 51750, 8));
        addItem(new GroceryItem("Cool Drinks", "02-Apr-2026", 36, 12000, "12-Apr-2026", 13800, 11));
        addItem(new GroceryItem("Carrot", "02-Apr-2026", 18, 22000, "20-Apr-2026", 25300, 5));
        addItem(new GroceryItem("Cucumber", "02-Apr-2026", 16, 18000, "20-Apr-2026", 20700, 5));
        addItem(new GroceryItem("Tomato", "02-Apr-2026", 22, 24000, "20-Apr-2026", 27600, 7));
        addItem(new GroceryItem("Beans", "02-Apr-2026", 20, 26000, "20-Apr-2026", 29900, 6));
        addItem(new GroceryItem("Peas", "02-Apr-2026", 15, 30000, "03-Apr-2026", 34500, 4));
        addItem(new GroceryItem("Potato Chips", "02-Apr-2026", 30, 28000, "13-Apr-2026", 32200, 9));
        addItem(new GroceryItem("Instant Noodles", "02-Apr-2026", 50, 4500, "18-Apr-2026", 5175, 15));
        addItem(new GroceryItem("Laundry Detergent", "02-Apr-2026", 12, 78000, "07-Apr-2026", 89700, 4));
        addItem(new GroceryItem("Fabric Softener", "02-Apr-2026", 10, 55000, "07-Apr-2026", 63250, 3));
        addItem(new GroceryItem("Dishwashing Liquid", "02-Apr-2026", 14, 40000, "04-Apr-2026", 46000, 4));
        addItem(new GroceryItem("Notebook", "02-Apr-2026", 25, 18000, "19-Apr-2026", 20700, 8));
        addItem(new GroceryItem("Pens", "02-Apr-2026", 40, 6000, "19-Apr-2026", 6900, 12));
        addItem(new GroceryItem("Pencils", "02-Apr-2026", 35, 4000, "19-Apr-2026", 4600, 10));
        addItem(new GroceryItem("Erasers", "02-Apr-2026", 30, 3000, "19-Apr-2026", 3450, 9));
        addItem(new GroceryItem("Markers", "02-Apr-2026", 18, 15000, "03-Apr-2026", 17250, 5));
        addItem(new GroceryItem("Apples", "02-Apr-2026", 20, 38000, "15-Apr-2026", 43700, 6));
        addItem(new GroceryItem("Bananas", "02-Apr-2026", 25, 24000, "06-Apr-2026", 27600, 8));
        addItem(new GroceryItem("Oranges", "02-Apr-2026", 18, 32000, "16-Apr-2026", 36800, 5));
        addItem(new GroceryItem("Milk", "02-Apr-2026", 24, 22000, "07-Apr-2026", 25300, 7));
        addItem(new GroceryItem("Bread", "02-Apr-2026", 20, 18000, "09-Apr-2026", 20700, 6));
        addItem(new GroceryItem("Cooking Oil", "02-Apr-2026", 16, 42000, "13-Apr-2026", 48300, 5));
        addItem(new GroceryItem("Sugar", "02-Apr-2026", 20, 21000, "09-Apr-2026", 24150, 6));
        addItem(new GroceryItem("Tea", "02-Apr-2026", 14, 26000, "10-Apr-2026", 29900, 4));
        addItem(new GroceryItem("Coffee", "02-Apr-2026", 18, 48000, "14-Apr-2026", 55200, 5));
        addItem(new GroceryItem("Biscuits", "02-Apr-2026", 28, 20000, "19-Apr-2026", 23000, 8));
    }

    public void addItem(GroceryItem item) {
        arrayListItems.add(item);
        linkedListItems.add(item);
    }

    public ArrayList<GroceryItem> searchArrayList(String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : arrayListItems) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    public ArrayList<GroceryItem> searchLinkedList(String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : linkedListItems) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    public void showResults(ArrayList<GroceryItem> results, String searchName,
                            String structureName, double runtimeMs) {
        System.out.println("\nSearching using " + structureName + "...");

        if (results.size() == 0) {
            System.out.println("No item found with name containing: " + searchName);
        } else {
            System.out.println("\n********** SEARCH RESULT FOUND **********");

            for (GroceryItem item : results) {
                item.displayHighlightedItem();
            }
        }

        System.out.printf("Search Runtime : %.6f ms\n", runtimeMs);
    }

    public void displayAllItems() {
        System.out.println("\nAll Grocery Items:");
        System.out.println("-----------------------------------------");

        for (GroceryItem item : arrayListItems) {
            item.displayItem();
        }
    }

    public ArrayList<GroceryItem> getArrayListItems() {
        return arrayListItems;
    }
}
