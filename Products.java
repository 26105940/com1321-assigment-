import java.util.Scanner;

/*
 * Handles all product inventory operations including CRUD and reporting.
 * Uses a fixed-size array of ReportData objects.
 */
public class Products {
    // Core data structures
    private Scanner keyboard = new Scanner(System.in);
    private ReportData[] stock = new ReportData[100];   // Max 100 products
    private int productCounter = 0;                     // Current number of items

    /*
     * Displays the main menu and processes the user's numeric selection using a switch.
     */
    public void processMainMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print Report.");
        System.out.print("(6) Exit Application >> ");

        int choice = readIntegerInput();   // Read as int for switch

        switch (choice) {
            case 1:
                captureNewProduct();
                break;
            case 2:
                searchProduct();
                break;
            case 3:
                updateProduct();
                break;
            case 4:
                deleteProduct();
                break;
            case 5:
                generateReport();
                break;
            case 6:
                // Exit – handled by the calling loop
                break;
            default:
                System.out.println("Invalid selection. Please enter a number between 1 and 6.");
        }
    }

    /*
     * Reads an integer from the user, handling parsing errors.
     * return the integer entered, or -1 if invalid.
     */
    private int readIntegerInput() {
        try {
            return Integer.parseInt(keyboard.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /*
     * Captures a new product by prompting for all details.
     * Validates category using a switch.
     */
    private void captureNewProduct() {
        if (productCounter >= stock.length) {
            System.out.println("Inventory is full! Cannot add more products.");
            return;
        }

        System.out.println("\nCAPTURE A NEW PRODUCT");
        System.out.println("*************************");

        // Product code
        System.out.print("Enter the product code: ");
        String code = keyboard.nextLine();

        // Product name
        System.out.print("Enter the product name: ");
        String name = keyboard.nextLine();

        // Category selection with switch
        String category = "";
        boolean categoryValid = false;
        do {
            System.out.println("Select the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("\nProduct category >> ");
            int catChoice = readIntegerInput();

            switch (catChoice) {
                case 1:
                    category = "Desktop Computer";
                    categoryValid = true;
                    break;
                case 2:
                    category = "Laptop";
                    categoryValid = true;
                    break;
                case 3:
                    category = "Tablet";
                    categoryValid = true;
                    break;
                case 4:
                    category = "Printer";
                    categoryValid = true;
                    break;
                case 5:
                    category = "Gaming Console";
                    categoryValid = true;
                    break;
                default:
                    System.out.println("Invalid category. Please choose 1–5.");
            }
        } while (!categoryValid);

        // Warranty selection (ternary, but could also be if/else)
        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years: ");
        String warrantyInput = keyboard.nextLine();
        String warranty = warrantyInput.equals("1") ? "6 months" : "2 years";

        // Price
        System.out.print("Enter the price for " + name + " >> ");
        double price = Double.parseDouble(keyboard.nextLine().trim());

        // Stock level
        System.out.print("Enter the stock level for " + name + " >> ");
        int stockLevel = Integer.parseInt(keyboard.nextLine().trim());

        // Supplier
        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = keyboard.nextLine();

        // Build and store the product
        ReportData newItem = new ReportData(code, name, category, warranty, price, stockLevel, supplier);
        addToInventory(newItem);
    }

    /*
     * Adds a product to the inventory array and increments the counter.
     */
    private void addToInventory(ReportData item) {
        stock[productCounter] = item;
        productCounter++;
        System.out.println("Product details have been saved successfully!!!");
    }

    /*
     * Locates a product by its code and returns its index, or -1 if not found.
     * return index of the product, or -1.
     */
    private int findProductIndex() {
        System.out.print("Enter the product code: ");
        String searchCode = keyboard.nextLine().trim();

        if (productCounter == 0) {
            System.out.println("Inventory is empty.");
            return -1;
        }

        for (int i = 0; i < productCounter; i++) {
            if (stock[i].getCode().equalsIgnoreCase(searchCode)) {
                return i;
            }
        }
        System.out.println("Product not found.");
        return -1;
    }

    /*
     * Searches for and displays a product by its code.
     */
    private void searchProduct() {
        int index = findProductIndex();
        if (index == -1) return;

        ReportData p = stock[index];
        System.out.println("*******************************************************");
        System.out.println("PRODUCT SEARCH RESULTS");
        System.out.println("*******************************************************");
        System.out.println("PRODUCT CODE:            " + p.getCode());
        System.out.println("PRODUCT NAME:            " + p.getName());
        System.out.println("PRODUCT WARRANTY:        " + p.getWarranty());
        System.out.println("PRODUCT CATEGORY:        " + p.getCategory());
        System.out.println("PRODUCT PRICE:           " + p.getPrice());
        System.out.println("PRODUCT STOCK LEVELS:    " + p.getStockLevel());
        System.out.println("PRODUCT SUPPLIER:        " + p.getSupplier());
        System.out.println("*******************************************************");
    }

    /*
     * Updates warranty, price, and/or stock for an existing product.
     */
    private void updateProduct() {
        int index = findProductIndex();
        if (index == -1) return;

        ReportData p = stock[index];

        // Update warranty
        System.out.print("Update the warranty? (y) Yes, (n) No: ");
        if (keyboard.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter (1) for 6 months or any other key for 2 years: ");
            String wChoice = keyboard.nextLine();
            p.setWarranty(wChoice.equals("1") ? "6 months" : "2 years");
        }

        // Update price
        System.out.print("Update the product price? (y) Yes, (n) No: ");
        if (keyboard.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter the new price for " + p.getName() + " >> ");
            double newPrice = Double.parseDouble(keyboard.nextLine().trim());
            p.setPrice(newPrice);
        }

        // Update stock
        System.out.print("Update the stock level? (y) Yes, (n) No: ");
        if (keyboard.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter the new stock level for " + p.getName() + " >> ");
            int newStock = Integer.parseInt(keyboard.nextLine().trim());
            p.setStockLevel(newStock);
        }

        System.out.println("Product details have been updated successfully!!!");
    }

    /*
     * Deletes a product after confirmation, shifting array elements to fill the gap.
     */
    private void deleteProduct() {
        int index = findProductIndex();
        if (index == -1) return;

        System.out.print("Are you sure you want to delete " + stock[index].getName() + "? (y) Yes, (n) No: ");
        if (keyboard.nextLine().equalsIgnoreCase("y")) {
            // Shift elements left to remove the item
            for (int i = index; i < productCounter - 1; i++) {
                stock[i] = stock[i + 1];
            }
            stock[productCounter - 1] = null;   // Clear last reference
            productCounter--;
            System.out.println("Product has been successfully deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    /*
     * Prints a full inventory report including totals and average value.
     */
    private void generateReport() {
        if (productCounter == 0) {
            System.out.println("No products in inventory.");
            return;
        }

        System.out.println("\nPRODUCT REPORT");
        System.out.println("=============================================================");

        double totalValue = 0.0;
        int itemNumber = 0;

        for (int i = 0; i < productCounter; i++) {
            ReportData p = stock[i];
            System.out.println("PRODUCT " + (++itemNumber));
            System.out.println("-------------------------------------------------------------");
            System.out.println("PRODUCT CODE>>         " + p.getCode());
            System.out.println("PRODUCT NAME>>         " + p.getName());
            System.out.println("PRODUCT WARRANTY>>     " + p.getWarranty());
            System.out.println("PRODUCT CATEGORY>>     " + p.getCategory());
            System.out.println("PRODUCT PRICE>>        " + p.getPrice());
            System.out.println("PRODUCT STOCK LEVEL>>  " + p.getStockLevel());
            System.out.println("PRODUCT SUPPLIER>>     " + p.getSupplier());
            System.out.println("-------------------------------------------------------------");
            totalValue += p.getPrice() * p.getStockLevel();
        }

        double average = totalValue / productCounter;
        System.out.println("=============================================================");
        System.out.println("TOTAL PRODUCT COUNT: " + productCounter);
        System.out.println("TOTAL PRODUCT VALUE: " + totalValue);
        System.out.println("AVERAGE PRODUCT VALUE: " + average);
    }

    /*
     * Asks the user if they want to continue or exit.
     * return true if the user wants to quit, false otherwise.
     */
    public boolean userWantsToQuit() {
        System.out.print("Enter (1) to launch menu or any other key to exit >> ");
        String input = keyboard.nextLine().trim();
        return !input.equals("1");   // true means quit
    }
}