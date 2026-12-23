package Quiz1_setD;
public class Book
{
    int id;
    String title, author;
    boolean isAvailable;

    static int totalBook = 0;
    static String libraryName = "AUST Library";

    Book(int id, String title, String author)
    {
        this.id = id;
        this.title = title;
        this.author = author;
        isAvailable = true;//set new book to available by default
        totalBook++;//increase book count when new book is added
    }
    //checks availability before borrowing
    void borrowBook()
    {
        if (isAvailable)//true(Book is available)
        {
            System.out.println("Borrowed.");
            isAvailable = false;//update availability
        } else
        {
            System.out.println("Not available");
        }
    }
    //checks if currently borrowed before returning
    void returnBook()
    {
        if (!isAvailable)
        {
            System.out.println("Returned");
            isAvailable = true;
        } else
        {
            System.out.println("Available");
        }
    }
    void information()
    {
        System.out.println("Id: " + id + "Title: " + title + "Author: " + author + "Available: " + isAvailable);
    }
    static void libraryName()
    {
        System.out.println("Library Name: " + libraryName);
    }
}

class Test
{
    public static void main(String[] args)
    {
        Book.libraryName();
        Book b1 = new Book(101, "Java Basics", "Tanvir");
        Book b2 = new Book(102, "OOP Concepts", "Hossain");

        System.out.println("Total books: " + Book.totalBook);

        // Book 1: borrow, return, display
        b1.borrowBook();
        b1.returnBook();
        b1.information();
        // Book 2: borrow, return, display
        b2.borrowBook();
        b2.returnBook();
        b2.information();
    }
}
