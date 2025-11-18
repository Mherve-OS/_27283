package _27283.Q1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainQ1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== STOCK MANAGEMENT SYSTEM (Q1) === | 27283");

        // ------- LISTS FOR REPORT -------
        List<StockItem> stockItems = new ArrayList<>();
        List<Purchase> purchases = new ArrayList<>();
        List<Sale> sales = new ArrayList<>();

        // ------- HOW MANY PRODUCTS -------
        int productCount = askNonNegative(sc, "How many products do you want to register? ");

        for (int i = 0; i < productCount; i++) {

            System.out.println("\n--- PRODUCT #" + (i + 1) + " --- | 27283");

            int id = askPositiveInt(sc, "Enter ID (>0): ");
            sc.nextLine(); // clear buffer

            LocalDate created = askDate(sc, "Enter created date (YYYY-MM-DD): ");
            LocalDate updated = askDate(sc, "Enter updated date (YYYY-MM-DD): ");

            String warehouseName = askNonEmpty(sc, "Warehouse name: ");
            String location = askNonEmpty(sc, "Warehouse location: ");
            String phone = askPhone(sc, "Warehouse phone (10 digits): ");

            String categoryName = askNonEmpty(sc, "Category name: ");
            String categoryCode = askCategoryCode(sc, "Category code (>=3 alphanumeric): ");

            String supplierName = askNonEmpty(sc, "Supplier name: ");
            String supplierEmail = askEmail(sc, "Supplier email: ");
            String supplierPhone = askPhone(sc, "Supplier phone: ");

            String productName = askNonEmpty(sc, "Product name: ");

            double unitPrice = askPositiveDouble(sc, "Unit price (>0): ");
            int stockLimit = askNonNegative(sc, "Stock limit (>=0): ");
            int quantityAvailable = askNonNegative(sc, "Quantity available (>=0): ");
            int reorderLevel = askNonNegative(sc, "Reorder level (>=0): ");

            // CREATE STOCK ITEM
            StockItem item = new StockItem(
                    id, created, updated,
                    warehouseName, location, phone,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel
            );

            stockItems.add(item);

            System.out.println("Product added successfully! | 27283");
        }

        // ------- PURCHASES -------
        int purchaseCount = askNonNegative(sc, "How many purchases do you want to record? ");
        sc.nextLine();

        for (int i = 0; i < purchaseCount; i++) {

            System.out.println("\n--- PURCHASE #" + (i + 1) + " --- | 27283");

            String productName = askNonEmpty(sc, "Product name: ");
            StockItem item = findStockItem(stockItems, productName);

            if (item == null) {
                System.out.println("Product not found! Purchase skipped. | 27283");
                continue;
            }

            LocalDate purchaseDate = askDate(sc, "Purchase date (YYYY-MM-DD): ");
            int purchasedQty = askPositiveInt(sc, "Purchased quantity (>0): ");
            sc.nextLine();
            String purchaseSupplierName = askNonEmpty(sc, "Purchase supplier name: ");

            // Update quantity
            item.setQuantityAvailable(item.getQuantityAvailable() + purchasedQty);

            Purchase p = new Purchase(
                    item.getId(), item.getCreatedDate(), item.getUpdatedDate(),
                    item.getWarehouseName(), item.getLocation(), item.getContactNumber(),
                    item.getCategoryName(), item.getCategoryCode(),
                    item.getSupplierName(), item.getSupplierEmail(), item.getSupplierPhone(),
                    item.getProductName(), item.getUnitPrice(), item.getStockLimit(),
                    item.getQuantityAvailable(), item.getReorderLevel(),
                    purchaseDate, purchasedQty, purchaseSupplierName
            );

            purchases.add(p);

            System.out.println("Purchase recorded! | 27283");
        }

        // ------- SALES -------
        int saleCount = askNonNegative(sc, "How many sales do you want to record? ");
        sc.nextLine();

        for (int i = 0; i < saleCount; i++) {

            System.out.println("\n--- SALE #" + (i + 1) + " --- | 27283");

            String productName = askNonEmpty(sc, "Product name: ");
            StockItem item = findStockItem(stockItems, productName);

            if (item == null) {
                System.out.println("Product not found! Sale skipped. | 27283");
                continue;
            }

            LocalDate saleDate = askDate(sc, "Sale date (YYYY-MM-DD): ");
            int soldQty = askPositiveInt(sc, "Sold quantity (>0): ");
            sc.nextLine();

            if (soldQty > item.getQuantityAvailable()) {
                System.out.println("Not enough stock! Sale skipped. | 27283");
                continue;
            }

            String customerName = askNonEmpty(sc, "Customer name: ");

            item.setQuantityAvailable(item.getQuantityAvailable() - soldQty);

            Sale s = new Sale(
                    item.getId(), item.getCreatedDate(), item.getUpdatedDate(),
                    item.getWarehouseName(), item.getLocation(), item.getContactNumber(),
                    item.getCategoryName(), item.getCategoryCode(),
                    item.getSupplierName(), item.getSupplierEmail(), item.getSupplierPhone(),
                    item.getProductName(), item.getUnitPrice(), item.getStockLimit(),
                    item.getQuantityAvailable(), item.getReorderLevel(),
                    LocalDate.now(), 0, item.getSupplierName(),
                    saleDate, soldQty, customerName
            );

            sales.add(s);

            System.out.println("Sale recorded! | 27283");
        }

        // ------- REPORT -------
        System.out.println("\n=== GENERATING REPORT === | 27283");

        // For report, we use the first stock item (structure requirement)
        StockItem base = stockItems.size() > 0
                ? stockItems.get(0)
                : new StockItem(1, LocalDate.now(), LocalDate.now(),
                "N/A", "N/A", "0000000000",
                "N/A", "N/A",
                "N/A", "none@example.com", "0000000000",
                "N/A", 0.0, 0, 0, 0);

        StockReport report = new StockReport(
                base.getId(), base.getCreatedDate(), base.getUpdatedDate(),
                base.getWarehouseName(), base.getLocation(), base.getContactNumber(),
                base.getCategoryName(), base.getCategoryCode(),
                base.getSupplierName(), base.getSupplierEmail(), base.getSupplierPhone(),
                base.getProductName(), base.getUnitPrice(), base.getStockLimit(),
                base.getQuantityAvailable(), base.getReorderLevel(),
                LocalDate.now(), 0, base.getSupplierName(),
                LocalDate.now(), 0, "N/A"
        );

        report.generateReport(stockItems, purchases, sales);

        System.out.println("=== REPORT COMPLETED === | 27283");

        sc.close();
    }

    // ------------------- VALIDATION METHODS -------------------

    public static StockItem findStockItem(List<StockItem> list, String name) {
        for (StockItem si : list) {
            if (si.getProductName().equalsIgnoreCase(name)) return si;
        }
        return null;
    }

    public static int askPositiveInt(Scanner sc, String msg) {
        int x = -1;
        while (x <= 0) {
            System.out.print(msg);
            if (sc.hasNextInt()) x = sc.nextInt();
            else sc.next();
            if (x <= 0) System.out.println("Must be > 0!");
        }
        return x;
    }

    public static int askNonNegative(Scanner sc, String msg) {
        int x = -1;
        while (x < 0) {
            System.out.print(msg);
            if (sc.hasNextInt()) x = sc.nextInt();
            else sc.next();
            if (x < 0) System.out.println("Must be >= 0!");
        }
        return x;
    }

    public static double askPositiveDouble(Scanner sc, String msg) {
        double x = -1;
        while (x <= 0) {
            System.out.print(msg);
            if (sc.hasNextDouble()) x = sc.nextDouble();
            else sc.next();
            if (x <= 0) System.out.println("Must be > 0!");
        }
        return x;
    }

    public static String askNonEmpty(Scanner sc, String msg) {
        String s = "";
        while (s.isBlank()) {
            System.out.print(msg);
            s = sc.nextLine().trim();
        }
        return s;
    }

    public static LocalDate askDate(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (s.matches("\\d{4}-\\d{2}-\\d{2}")) return LocalDate.parse(s);
            System.out.println("Invalid date! Use YYYY-MM-DD!");
        }
    }

    public static String askPhone(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (s.matches("\\d{10}")) return s;
            System.out.println("Invalid phone! Must be exactly 10 digits!");
        }
    }

    public static String askEmail(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (s.contains("@") && s.contains(".")) return s;
            System.out.println("Invalid email address!");
        }
    }

    public static String askCategoryCode(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (s.length() >= 3 && s.matches("[A-Za-z0-9]+")) return s;
            System.out.println("Invalid category code! Must be >=3 alphanumeric!");
        }
    }
}
