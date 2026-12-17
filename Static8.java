class Book {
    int isbn;
    String title, author;
    static int count = 0;

    static {
        System.out.println("Library System Ready");
    }

    Book(int i, String t, String a) {
        isbn = i;
        title = t;
        author = a;
        count++;
    }
}

public class Static8 {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java", "James");
        Book b2 = new Book(102, "Python", "Guido");

        System.out.println(b1.isbn + " " + b1.title + " " + b1.author);
        System.out.println(b2.isbn + " " + b2.title + " " + b2.author);

        System.out.println("Total Books: " + Book.count);
    }
}