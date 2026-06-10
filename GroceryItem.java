public class GroceryItem {
    private String itemName;
    private String purchaseDate;
    private int qty;
    private int purchasePrice;
    private String saleDate;
    private int salePrice;
    private int saleQty;
    private int profit;

    public GroceryItem(String itemName, String purchaseDate, int qty, int purchasePrice,
                       String saleDate, int salePrice, int saleQty) {
        this.itemName = itemName;
        this.purchaseDate = purchaseDate;
        this.qty = qty;
        this.purchasePrice = purchasePrice;
        this.saleDate = saleDate;
        this.salePrice = salePrice;
        this.saleQty = saleQty;

        // this is the Profit Formula:
        // after using this formula Profit = (Sale Price - Purchase Price) * Sale Qty
        this.profit = (salePrice - purchasePrice) * saleQty;
    }

    public String getItemName() {
        return itemName;
    }

    public void displayItem() {
        System.out.println("Item Name      : " + itemName);
        System.out.println("Purchase Date  : " + purchaseDate);
        System.out.println("Qty            : " + qty);
        System.out.println("Purchase Price : IDR " + purchasePrice);
        System.out.println("Sale Date      : " + saleDate);
        System.out.println("Sale Price     : IDR " + salePrice);
        System.out.println("Sale Qty       : " + saleQty);
        System.out.println("Profit         : IDR " + profit);
        System.out.println("-----------------------------------------");
    }

    public void displayHighlightedItem() {
        
        System.out.println(">>> MATCHED ITEM <<<");
        displayItem();
        System.out.println("***");
    }
}
