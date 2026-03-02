package com.co.screenplay.project.models;

import lombok.Getter;

@Getter
public class UserInformation {
    private final String name;
    private final String country;
    private final String city;
    private final String card;
    private final String month;
    private final String year;


    public UserInformation(String name, String country, String city, String card, String month, String year) {
        this.name = name;
        this.country = country;
        this.city = city;
        this.card = card;
        this.month = month;
        this.year = year;
    }
}
