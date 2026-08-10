import java.util.Scanner;

class Book {
    private int bookId;
    private String author;
    private String title;

    public void setBook() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book id: ");
        bookId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the book title: ");
        title = sc.nextLine();
        System.out.print("Enter the book author: ");
        author = sc.nextLine();
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}

class BookUtility {
    public static void displayBook(Book b) {
        System.out.println("Book id: " + b.getBookId());
        System.out.println("Title: " + b.getTitle());
        System.out.println("Author: " + b.getAuthor());
    }
}

public class Main1 {
    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book();

        System.out.println("Enter Book 1 Details");
        book1.setBook();
        System.out.println("Enter Book 2 Details");
        book2.setBook();

        System.out.println();
        System.out.println("Book 1:");
        BookUtility.displayBook(book1);
        System.out.println();
        System.out.println("Book 2:");
        BookUtility.displayBook(book2);
    }
}




