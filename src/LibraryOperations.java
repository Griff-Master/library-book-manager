import java.util.ArrayList;
public interface LibraryOperations {
    void addBook(Book book)throws DuplicateIsbnException;
    boolean removeBook(String isbn);
    Book findByIsbn(String isbn);
    ArrayList<Book>searchByTitle(String keyword);
    ArrayList<Book>searchByAuthor(String author);
    ArrayList<Book>getAllBooks();
    void sortBooksByTitle();
    void sortBooksByYearPublished();
    boolean borrowBooks(String isbn);
    boolean returnBooks(String isbn);
}
