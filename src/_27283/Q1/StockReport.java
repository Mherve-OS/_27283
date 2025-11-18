package _27283.Q1;

import java.time.LocalDate;
import java.util.List;

public final class StockReport extends Inventory {

    public StockReport(
            int id, LocalDate createdDate, LocalDate updatedDate,
            String warehouseName, String location, String contactNumber,
            String categoryName, String categoryCode,
            String supplierName, String supplierEmail, String supplierPhone,
            String productName, double unitPrice, int stockLimit,
            int quantityAvailable, int reorderLevel,
            LocalDate purchaseDate, int purchasedQty, String purchaseSupplierName,
            LocalDate saleDate, int soldQty, String customerName
    ) {
        super(id, createdDate, updatedDate,
                warehouseName, location, contactNumber,
                categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchaseDate, purchasedQty, purchaseSupplierName,
                saleDate, soldQty, customerName);
    }

    // ---- REPORT METHOD ----
    public void generateReport(
            List<StockItem> stockItems,
            List<Purchase> purchases,
            List<Sale> sales
    ) {
        System.out.println("======== STOCK REPORT ======== | 27283");

        System.out.println("Total Products: " + stockItems.size() + " | 27283");

        System.out.println("------ Stock Items ------ | 27283");
        for (StockItem si : stockItems) {
            System.out.println(
                    si.getProductName() + " | Qty: " +
                            si.getQuantityAvailable() + " | 27283"
            );
        }

        System.out.println("------ Purchases ------ | 27283");
        for (Purchase p : purchases) {
            System.out.println(
                    p.getProductName() + " | Purchased: " +
                            p.getPurchasedQuantity() + " | 27283"
            );
        }

        System.out.println("------ Sales ------ | 27283");
        for (Sale s : sales) {
            System.out.println(
                    s.getProductName() + " | Sold: " +
                            s.getSoldQuantity() + " | 27283"
            );
        }

        System.out.println("======== END OF REPORT ======== | 27283");
    }
}
