package main.java.university;

public class Book {
    String title;
    String author;
    int pages;

    Book (String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    void printInfo () {
        System.out.println("Автор: " + author + ", Книга: "
                + title + ", Кол-во страниц: " + pages);
    }
}