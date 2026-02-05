package ru.netology.deals;

public class Sale extends Deal {
    public Sale(String title, int price) {
        super("Продажа " + title + " на " + price + " руб.", price, 0);
    }
}
