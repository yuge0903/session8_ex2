class Book {
    String title;
    String author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
}

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Java Programming", "Nguyen Van A", 150000);

        System.out.println("Title: " + book1.title);
        System.out.println("Author: " + book1.author);
        System.out.println("Price: " + book1.price);
    }
}