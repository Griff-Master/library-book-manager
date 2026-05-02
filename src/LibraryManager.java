import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;
import java.io.*;
import java.util.Iterator;

public class LibraryManager implements LibraryOperations {
    private ArrayList<Book> books = new ArrayList<>();
    private HashMap<String, Book> bookByIsbn = new HashMap<>();
    private final String FILE_NAME = "books.txt";

    public LibraryManager() {
        loadData();
    }

    private void loadData() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(", ");

                Book b = new Book(p[0], p[1], p[2], p[3], Integer.parseInt(p[4]), Boolean.parseBoolean(p[5]));
                books.add(b);
                bookByIsbn.put(b.getIsbn(), b);
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Load error: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Book b : books) {
                writer.write(b.getIsbn() + ", " + b.getTitle() + ", " + b.getAuthor() + ", " + b.getCategory() + ", " + b.getYearPublished() + ", " + b.isAvailable());
                writer.newLine();
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Save Error: " + e.getMessage());
        }
    }

    @Override
    public void addBook(Book book) throws DuplicateIsbnException {
        if (bookByIsbn.containsKey(book.getIsbn())) {
            throw new DuplicateIsbnException("Duplicate ISBN not allowed!");
        }
        books.add(book);
        bookByIsbn.put(book.getIsbn(), book);
        saveToFile();
    }

    @Override
    public boolean removeBook(String isbn) {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getIsbn().equals(isbn)) {
                it.remove();
                bookByIsbn.remove(isbn);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public Book findByIsbn(String isbn) {
        return bookByIsbn.get(isbn);
    }

    @Override
    public ArrayList<Book> searchByTitle(String keyword) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public ArrayList<Book> searchByAuthor(String author) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    @Override
    public void sortBooksByTitle() {

            books.sort(new Comparator<Book>() {
                public int compare(Book b1, Book b2) {
                    return b1.getTitle().compareToIgnoreCase(b2.getTitle());
                }
            });
        }


    @Override
    public void sortBooksByYearPublished() {

            books.sort(new Comparator<Book>() {
                public int compare(Book b1, Book b2) {
                    return Integer.compare(b1.getYearPublished(), b2.getYearPublished());
                }
            });
        }



    @Override
    public boolean borrowBooks(String isbn) {
        Book b = bookByIsbn.get(isbn);
        if (b != null && b.isAvailable()) {
            b.setAvailable(false);
            saveToFile();
            return true;
        }
        return false;
    }

    @Override
    public boolean returnBooks(String isbn) {
        Book b = bookByIsbn.get(isbn);
        if (b != null && !b.isAvailable()) {
            b.setAvailable(true);
            saveToFile();
            return true;
        }
        return false;
    }

    // Extensions
    public void sortBooksByAuthor() {

            books.sort(new Comparator<Book>() {
                public int compare(Book b1, Book b2) {
                    return b1.getAuthor().compareToIgnoreCase(b2.getAuthor());
                }
            });

    }

    public ArrayList<Book> getBorrowedBooks() {
     ArrayList<Book>result = new ArrayList<>();
        for (Book b : books) {
            if (!b.isAvailable()) {
                result.add(b);
            }
        }
        return result;
    }
    public  ArrayList<Book> filterByCategory(String category){
        ArrayList<Book>result = new ArrayList<>();
        for(Book b : books){
            if(b.getCategory().equalsIgnoreCase(category)){
                result.add(b);
            }
        }
        return result;
    }

}