package ru.netology.taxes;

public class USN15 extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        if (debit - credit <= 0) {
            return 0;
        }

        return Math.toIntExact(Math.round((debit - credit) * 0.15));
    }
}
