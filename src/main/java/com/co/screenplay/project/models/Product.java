package com.co.screenplay.project.models;

import lombok.Getter;

@Getter
public class Product {
    private final String name;
    private int price;


    public Product(String name) {
        this.name = name;
    }
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}
