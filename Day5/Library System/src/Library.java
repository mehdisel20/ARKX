import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
        System.out.println("Book aded: " + book.getTitle());
    }

    public void displayAllBooks(){
        System.out.println("\n=== Library Collection ===");
        for (Book b : books){
            b.displayInfo();
        }
    }
}
