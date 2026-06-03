package com.aittr.homework13;

import java.util.Comparator;

public class ComparatorBooksByPagesReverse implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        int pages1 = b1.getPages();
        int pages2 = b2.getPages();

        return Integer.compare(pages2, pages1);
    }
}
