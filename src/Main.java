import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryManager lib = new LibraryManager();
        try {
            lib.addBook(new Book("111", "Java Basics", "David", "Programming", 2024, true));
            lib.addBook(new Book("112", "Python Basics", "Johnson", "Programming", 2017, true));
            lib.addBook(new Book("113", "Html", "Gregory", "Programming", 2023, true));
            lib.addBook(new Book("211", "Microeconomics", "Geoffry", "Business", 2025, true));
            lib.addBook(new Book("212", "Macroeconomics", "Gilbert", "Business", 2022, true));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        while (true) {
            System.out.println("\n------LIBRARY BOOK MANAGER-------");
            System.out.println("1. Add book");
            System.out.println("2. View all books");
            System.out.println("3. Search by title");
            System.out.println("4. Search by Author");
            System.out.println("5. Find by ISBN");
            System.out.println("6. Sort by title");
            System.out.println("7. Sort by year");
            System.out.println("8. Sort by  author");
            System.out.println("9. Borrow book");
            System.out.println("10. Return Book");
            System.out.println("11. Show borrowed books");
            System.out.println("12. Filter by category");
            System.out.println("13.Remove book");
            System.out.println("14. Exit");
            System.out.println("-------------------------------------");
            System.out.print("\nChoose option: ");
            int option;
            while (true) {
                if (scanner.hasNextInt()) {
                    option = scanner.nextInt();
                    scanner.nextLine(); // clear newline
                    break;
                } else {
                    System.out.println("Invalid input. Enter a number.");
                    scanner.nextLine(); // clear invalid input
                    System.out.print("Choose option: ");
                }
            }

            try {
                switch (option) {
                    case 1 -> {
                        System.out.print("ISBN: ");
                        String isbn = scanner.nextLine().trim();
                        System.out.print("Title: ");
                        String title = scanner.nextLine().trim();
                        System.out.print("Author: ");
                        String author = scanner.nextLine().trim();
                        System.out.print("Category: ");
                        String category = scanner.nextLine().trim();
                        System.out.print("Year: ");
                        int year = scanner.nextInt();
                        lib.addBook(new Book(isbn, title, author, category, year, true));
                        System.out.print("Book added successfully");
                        break;
                    }
                    case 2 -> {
                        ArrayList<Book> allBooks = lib.getAllBooks();

                        if (allBooks.isEmpty()) {
                            System.out.println("No books found.");
                        } else {
                            System.out.println("\n--- ALL BOOKS ---");
                            for (Book b : allBooks) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 3 -> {
                        System.out.print("Keyword: ");
                        String keyword = scanner.nextLine().trim();

                        ArrayList<Book> results = lib.searchByTitle(keyword);

                        if (results.isEmpty()) {
                            System.out.println("No books found with that title.");
                        } else {
                            System.out.println("\n--- SEARCH RESULTS ---");
                            for (Book b : results) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 4 -> {
                        System.out.print("Author: ");
                        String authorName = scanner.nextLine().trim();

                        ArrayList<Book> results = lib.searchByAuthor(authorName);

                        if (results.isEmpty()) {
                            System.out.println("No books found for that author.");
                        } else {
                            System.out.println("\n--- SEARCH RESULTS ---");
                            for (Book b : results) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 5 -> {
                        System.out.print("ISBN: ");
                        String isbnSearch = scanner.nextLine().trim();

                        Book found = lib.findByIsbn(isbnSearch);

                        if (found == null) {
                            System.out.println("Book not found.");
                        } else {
                            System.out.println("\n--- BOOK FOUND ---");
                            System.out.println(found);
                        }
                        break;
                    }
                    case 6 -> {
                        ArrayList<Book> books = lib.getAllBooks();

                        if (books.isEmpty()) {
                            System.out.println("No books to sort.");
                        } else {
                            System.out.println("\n--- BEFORE SORT (TITLE) ---");
                            for (Book b : books) {
                                System.out.println(b);
                            }

                            lib.sortBooksByTitle();

                            System.out.println("\n--- AFTER SORT (TITLE) ---");
                            for (Book b : books) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 7 -> {
                        ArrayList<Book> books = lib.getAllBooks();

                        if (books.isEmpty()) {
                            System.out.println("No books to sort.");
                        } else {
                            System.out.println("\n--- BEFORE SORT (YEAR) ---");
                            for (Book b : books) {
                                System.out.println(b);
                            }

                            lib.sortBooksByYearPublished();

                            System.out.println("\n--- AFTER SORT (YEAR) ---");
                            for (Book b : books) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 8 -> {
                        ArrayList<Book> books = lib.getAllBooks();

                        if (books.isEmpty()) {
                            System.out.println("No books to sort.");
                        } else {
                            System.out.println("\n--- BEFORE SORT (AUTHOR) ---");
                            for (Book b : books) {
                                System.out.println(b);
                            }

                            lib.sortBooksByAuthor();

                            System.out.println("\n--- AFTER SORT (AUTHOR) ---");
                            for (Book b : books) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 9 -> {
                        System.out.print("ISBN: ");
                        String borrowIsbn = scanner.nextLine().trim();

                        if (lib.borrowBooks(borrowIsbn)) {
                            System.out.println("Book borrowed successfully.");
                        } else {
                            System.out.println("Borrowing failed. Library doesn't have the book you want");
                        }
                        break;

                    }
                    case 10 -> {
                        System.out.print("ISBN: ");
                        String returnIsbn = scanner.nextLine().trim();

                        if (lib.returnBooks(returnIsbn)) {
                            System.out.println("Book returned successfully.");
                        } else {
                            System.out.println("Return failed. The book doesn't belong to the library");
                        }
                        break;
                    }
                    case 11 -> {
                        ArrayList<Book> borrowed = lib.getBorrowedBooks();
                        if (borrowed.isEmpty()) {
                            System.out.println("No borrowed books.");
                        } else {
                            System.out.println("\n--- BORROWED BOOKS ---");
                            for (Book b : borrowed) {
                                System.out.println(b);
                            }
                        }
                        break;
                    }
                    case 12 -> {
                        System.out.print("Category: ");
                        String cat = scanner.nextLine().trim();

                        ArrayList<Book> categoryResults = lib.filterByCategory(cat);

                        if (categoryResults.isEmpty()) {
                            System.out.println("No books found in that category.");
                        } else {
                            System.out.println("\n--- CATEGORY RESULTS ---");
                            for (Book b : categoryResults) {
                                System.out.println(b);
                            }
                        }
                        break;

                    }
                    case 13 -> {
                        System.out.print("ISBN: ");
                        String removeIsbn = scanner.nextLine().trim();

                        if (lib.removeBook(removeIsbn)) {
                            System.out.println("Book removed.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;
                    }
                    case 14 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}