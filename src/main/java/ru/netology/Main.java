package ru.netology;

import ru.netology.deals.Deal;
import ru.netology.deals.Expenditure;
import ru.netology.deals.Sale;
import ru.netology.taxes.USN15;
import ru.netology.taxes.USN6;

public class Main {
    public static void main(String[] args) {
        Company company = new Company("IT-Company", new USN6());
        company.shiftMoney(100);
        company.payTaxes();

        company.setTaxSystem(new USN15());
        company.shiftMoney(150);
        company.shiftMoney(-50);
        company.payTaxes();

        int difference = company.applyDeals(new Deal[]{
                new Sale("Book1", 100),
                new Sale("Book2", 200),
                new Expenditure("Book1", 70),
                new Expenditure("Book2", 160)
        });
        System.out.println("Apply deals: " + difference);
    }
}