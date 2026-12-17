package practice07;

public class BookItem {
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    public BookItem(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public boolean borrowBook() {
        if (!isAvailable) {
            return false;
        }
        this.isAvailable = false;
        return true;
    }

    public void returnBook() {
        this.isAvailable = true;
    }

    public void printBook() {
        String status = isAvailable ? "Доступна" : "Видана";
        System.out.println("[" + isbn + "] \"" + title + "\" — " + author + " (" + status + ")");
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
