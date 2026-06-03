package com.aittr.homework13;

import java.util.Comparator;

public class ComparatorBooksByAuthorThenTitleReverse implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        String author1 = b1.getAuthor();
        String author2 = b2.getAuthor();

        int authorResult =
                author2.compareToIgnoreCase(author1);

        if (authorResult != 0) {
            return authorResult;
        }

        String title1 = b1.getTitle();
        String title2 = b2.getTitle();

        return title1.compareToIgnoreCase(title2);
    }
}