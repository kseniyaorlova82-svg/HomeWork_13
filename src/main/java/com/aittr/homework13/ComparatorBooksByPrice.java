package com.aittr.homework13;

import java.util.Comparator;

public class ComparatorBooksByPrice implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        double price1 = b1.getPrice();
        double price2 = b2.getPrice();

        return Double.compare(price1, price2);
    }
}