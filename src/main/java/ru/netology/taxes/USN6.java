package ru.netology.taxes;

public class USN6 extends TaxSystem {
    @Override
    public int calcTaxFor(int debit) {
        if (debit <= 0) {
            return 0;
        }

        return Math.toIntExact(Math.round(debit * 0.06));
    }
}
