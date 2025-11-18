package _27283.Q1;

import java.time.LocalDate;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     LocalDate purchaseDate, int purchasedQty, String purchaseSupplierName,
                     LocalDate saleDate, int soldQty, String customerName) {

        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchaseDate, purchasedQty, purchaseSupplierName,
                saleDate, soldQty, customerName);

        totalItems = quantityAvailable;
        stockValue = quantityAvailable * unitPrice;
    }

    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }
}
