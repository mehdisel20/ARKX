public class LibrarySystem {
    public static void main(String[] args){
        Library library =  new Library();

        FictionBook f1 = new FictionBook("The Hobbit", "J.R.R. Tolkien", "978-0345339683", "Fantasy");
        FictionBook f2 = new FictionBook("1984", "George Orwell", "978-0451524935", "Dystopian");
        NonFictionBook nf1 = new NonFictionBook("A Brief History of Time", "Stephen Hawking", "978-0553380163", "Science");

        library.addBook(f1);
        library.addBook(f2);
        library.addBook(nf1);

        library.displayAllBooks();
    }
}
