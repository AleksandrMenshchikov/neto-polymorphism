package ru.netology;

import ru.netology.deals.Deal;
import ru.netology.taxes.TaxSystem;

public class Company {
    private final String title;
    private int debit;
    private int credit;
    private TaxSystem taxSystem;

    public Company(String title, TaxSystem taxSystem) {
        this.title = title;
        this.taxSystem = taxSystem;
    }

    public void shiftMoney(int amount) {
        if (amount > 0) {
            this.debit += amount;
        } else if (amount < 0) {
            this.credit = Math.abs(amount);
        }
    }

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }

    public void payTaxes() {
        int tax = 0;

        if (this.debit > 0 && this.credit > 0) {
            tax = taxSystem.calcTaxFor(this.debit, this.credit);
        } else if (this.debit > 0 && this.credit == 0) {
            tax = taxSystem.calcTaxFor(this.debit);
        }

        System.out.printf("Компания %s уплатила налог в размере: %d руб.\n", this.title, tax);

        this.debit = 0;
        this.credit = 0;
    }

    public int applyDeals(Deal[] deals) {
        int result = 0;

        for (Deal deal : deals) {
            if (deal.getDebitChange() > 0) {
                this.debit += deal.getDebitChange();
                result += deal.getDebitChange();
            } else if (deal.getCreditChange() > 0) {
                this.credit += deal.getCreditChange();
                result -= deal.getCreditChange();
            }
        }

        this.payTaxes();
        return result;
    }
}
