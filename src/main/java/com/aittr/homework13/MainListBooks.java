package com.aittr.homework13;

import java.util.LinkedList;

public class MainListBooks {

    public static void main(String[] args) {

        LinkedList<Book> list = new LinkedList<>();

        Book b1 = new Book("Leo Tolstoy", "War and Peace", 1225, 24.99);
        Book b2 = new Book("Leo Tolstoy", "Anna Karenina", 864, 22.50);
        Book b3 = new Book("Leo Tolstoy", "Resurrection", 608, 19.99);

        Book b4 = new Book("Fyodor Dostoevsky", "Crime and Punishment", 671, 21.99);
        Book b5 = new Book("Fyodor Dostoevsky", "The Brothers Karamazov", 824, 23.99);
        Book b6 = new Book("Fyodor Dostoevsky", "The Idiot", 656, 20.50);
        Book b7 = new Book("Fyodor Dostoevsky", "Demons", 768, 22.99);

        Book b8 = new Book("Stephen King", "Carrie", 199, 9.99);
        Book b9 = new Book("Stephen King", "It", 1138, 19.99);
        Book b10 = new Book("Stephen King", "Misery", 370, 12.99);
        Book b11 = new Book("Stephen King", "The Shining", 447, 14.99);

        Book b12 = new Book("J.K. Rowling", "Harry Potter and the Chamber of Secrets", 341, 16.50);
        Book b13 = new Book("J.K. Rowling", "Harry Potter and the Goblet of Fire", 636, 18.75);
        Book b14 = new Book("J.K. Rowling", "Harry Potter and the Philosopher's Stone", 223, 15.99);

        list.add(b1);
        list.add(b2);
        list.add(b3);
        list.add(b4);
        list.add(b5);
        list.add(b6);
        list.add(b7);
        list.add(b8);
        list.add(b9);
        list.add(b10);
        list.add(b11);
        list.add(b12);
        list.add(b13);
        list.add(b14);

        System.out.println("Original list:");
        printBooksList(list);

        System.out.println("Advanced through compareTo: author A-Z, title A-Z:");
        list.sort(null);
        printBooksList(list);

        System.out.println("Sort by pages reverse: 100 -> 0:");
        list.sort(new ComparatorBooksByPagesReverse());
        printBooksList(list);

        System.out.println("Sort by price: 0.0 -> 100.0:");
        list.sort(new ComparatorBooksByPrice());
        printBooksList(list);

        System.out.println("Sort by title A-Z:");
        list.sort(new ComparatorBooksByTitle());
        printBooksList(list);

        System.out.println("Sort by title reverse Z-A:");
        list.sort(new ComparatorBooksByTitleReverse());
        printBooksList(list);

        System.out.println("Advanced through Comparator: author A-Z, title A-Z:");
        list.sort(new ComparatorBooksByAuthorThenTitle());
        printBooksList(list);

        System.out.println("Advanced reverse through Comparator: author Z-A, title A-Z:");
        list.sort(new ComparatorBooksByAuthorThenTitleReverse());
        printBooksList(list);
    }

    private static void printBooksList(LinkedList<Book> list) {
        for (Book b : list) {
            System.out.println(b);
        }

        System.out.println("************************************");
    }
}