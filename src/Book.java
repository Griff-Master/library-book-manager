public class Book {
    private String isbn;
    private String title;
    private String author;
    private String category;
    private int yearPublished;
    private boolean available;
    public Book(String isbn, String title, String author, String category, int yearPublished, boolean available) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.yearPublished = yearPublished;
        this.available = available;

    }
    // Getters
    public String getIsbn(){
        return isbn;
    }
    public String getTitle(){
        return title;

    }
    public String getAuthor(){
        return author;
    }
    public String getCategory(){
        return category;
    }
    public int getYearPublished(){
        return yearPublished;
    }
    public boolean isAvailable(){
     return  available;
    }
    // Setters
    public void setIsbn(String isbn){
        this.isbn = isbn;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setYearPublished(int yearPublished){
        this.yearPublished = yearPublished;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }
    @Override
    public String toString() {
        return "ISBN: " + isbn +
                " | Title: " + title +
                " | Author: " + author +
                " | Category: " + category +
                " | Year: " + yearPublished +
                " | Available: " + (available ? "Yes" : "Borrowed");
    }
}
