package ru.netology.deals;

public class Expenditure extends Deal {
    public Expenditure(String title, int price) {
        super("Покупка " + title + " на " + price + " руб.", 0, price);
    }
}
