package com.co.screenplay.project.models;

public class Product {
    private String name;
    private String description;
    private int price;
    private String category;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Product(String name) {
        this.name = name;
    }
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}
