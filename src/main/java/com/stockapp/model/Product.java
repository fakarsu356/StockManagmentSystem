package com.stockapp.model;

import java.time.LocalDate;

public class Product {

    private int id;
    private String name;
    private String brand;
    private String category;

    private double price;
    private int quantity;
    private String unit;

    private String barcode;
    private String supplier;

    private LocalDate productionDate;
    private LocalDate expirationDate;

    public Product(int id,
                   String name,
                   String brand,
                   String category,
                   double price,
                   int quantity,
                   String unit,
                   String barcode,
                   String supplier,
                   LocalDate productionDate,
                   LocalDate expirationDate) {

        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;

        this.price = price;
        this.quantity = quantity;
        this.unit = unit;

        this.barcode = barcode;
        this.supplier = supplier;

        this.productionDate = productionDate;
        this.expirationDate = expirationDate;
    }

   
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getSupplier() {
        return supplier;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

   

    public boolean isExpired(LocalDate today) {
        if (expirationDate == null) {
            return false;
        }
        return today.isAfter(expirationDate);
    }

    public boolean hasStock() {
        return quantity > 0;
    }

    public boolean isSellable(LocalDate today) {
        if (!hasStock()) {
            return false;
        }
        if (isExpired(today)) {
            return false;
        }
        return true;
    }

    public boolean decreaseStock(int amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount > quantity) {
            return false;
        }
        quantity = quantity - amount;
        return true;
    }
@Override
public String toString() {
    return "--- ÜRÜN DETAYI ---\n" +
           "ID: " + getId() + "\n" +
           "NAME: " + getName() + "\n" +
           "BRAND: " + getBrand() + "\n" +
           "CATEGORY: " + getCategory() + "\n" +
           "PRICE: " + getPrice() + "\n" +
           "QUANTITY: " + getQuantity() + " " + getUnit() + "\n" +
           "BARCODE: " + getBarcode() + "\n" +
           "SUPPLIER: " + getSupplier() + "\n" +
           "PROD. DATE: " + getProductionDate() + "\n" +
           "EXP. DATE: " + getExpirationDate();
}


public void setId(int id) {
    this.id = id;
}


public void setName(String name) {
    this.name = name;
}


public void setBrand(String brand) {
    this.brand = brand;
}


public void setCategory(String category) {
    this.category = category;
}


public void setPrice(double price) {
    this.price = price;
}


public void setQuantity(int quantity) {
    this.quantity = quantity;
}


public void setUnit(String unit) {
    this.unit = unit;
}


public void setBarcode(String barcode) {
    this.barcode = barcode;
}


public void setSupplier(String supplier) {
    this.supplier = supplier;
}


public void setProductionDate(LocalDate productionDate) {
    this.productionDate = productionDate;
}


public void setExpirationDate(LocalDate expirationDate) {
    this.expirationDate = expirationDate;
}
}
