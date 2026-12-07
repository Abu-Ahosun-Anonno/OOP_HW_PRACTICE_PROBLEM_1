public class Book {
    private String title;
    private String author;

    public Book(String title) {
        this.title = title;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void display() {
        System.out.println("Title: " + this.title + " | Author: " + this.author);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Clean Code", "Robert C. Martin");

        b1.display();
        b2.display();
    }
}