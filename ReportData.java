public class ReportData {
    // Private instance variables storing attributes for a single product entry
    private String itemCode;
    private String itemName;
    private String itemCategory;
    private String itemWarranty;
    private double itemPrice;
    private int itemStock;
    private String itemSupplier;

    // Parameterized constructor initializing all product properties upon instantiation
    public ReportData(String itemCode, String itemName, String itemCategory, String itemWarranty, double itemPrice, int itemStock, String itemSupplier) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.itemWarranty = itemWarranty;
        this.itemPrice = itemPrice;
        this.itemStock = itemStock;
        this.itemSupplier = itemSupplier;
    }

    // Accessor and Mutator methods for encapsulating field operations
    public String getCode() {
        return itemCode;
    }

    public void setCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getName() {
        return itemName;
    }

    public void setName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return itemCategory;
    }

    public void setCategory(String itemCategory) {
        this.itemCategory = itemCategory;
    }

    public String getWarranty() {
        return itemWarranty;
    }

    public void setWarranty(String itemWarranty) {
        this.itemWarranty = itemWarranty;
    }

    public double getPrice() {
        return itemPrice;
    }

    public void setPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

    public int getStockLevel() {
        return itemStock;
    }

    public void setStockLevel(int itemStock) {
        this.itemStock = itemStock;
    }

    public String getSupplier() {
        return itemSupplier;
    }

    public void setSupplier(String itemSupplier) {
        this.itemSupplier = itemSupplier;
    }
}