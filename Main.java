package app;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {

    public static void main(String[] args) {

        BigDecimal income = new BigDecimal("1000"); // income example
        BigDecimal tax;

        if (income.compareTo(new BigDecimal("10000")) <= 0) {
            tax = income.multiply(new BigDecimal("0.025"));
        } else if (income.compareTo(new BigDecimal("25000")) <= 0) {
            tax = income.multiply(new BigDecimal("0.043"));
        } else {
            tax = income.multiply(new BigDecimal("0.067"));
        }

        tax = tax.setScale(2, RoundingMode.HALF_UP);

        System.out.println("Income: " + income);
        System.out.println("Tax: " + tax);
    }
}