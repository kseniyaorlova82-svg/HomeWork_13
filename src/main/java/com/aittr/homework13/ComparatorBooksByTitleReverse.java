package com.aittr.homework13;

import java.util.Comparator;

public class ComparatorBooksByTitleReverse implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        String title1 = b1.getTitle();
        String title2 = b2.getTitle();

        return title2.compareToIgnoreCase(title1);
    }
}
