package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Library {
    static void main() {
        Author author = new Author("Ion Creanga", "ic@gmail.com");
        Book book = new Book ("Pupaza din tei", 1900, author, 333.44);
        System.out.println("Book " + (book.name) + "(" + (book.price) + " RON" + ")," + " by "+ (author.name) + ", published in " + (book.year));

    }
}
