package com.ProdCRUD_Handson.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String vendor;
    private int price;
    private String stock;
    private String currency;
    private String imageUrl;
    
    @Column(unique = true)
    private int sku;

    public Product() {}

    public Product(String name, String description, String vendor, int price, String stock, String currency, String imageUrl, int sku) {
        this.name = name;
        this.description = description;
        this.vendor = vendor;
        this.price = price;
        this.stock = stock;
        this.currency = currency;
        this.imageUrl = imageUrl;
        this.sku = sku;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getVendor() { return vendor; }
    public int getPrice() { return price; }
    public String getStock() { return stock; }
    public String getCurrency() { return currency; }
    public String getImageUrl() { return imageUrl; }
    public int getSku() { return sku; }

    public void setPrice(int price) { this.price = price; }
    public void setStock(String stock) { this.stock = stock; }
}