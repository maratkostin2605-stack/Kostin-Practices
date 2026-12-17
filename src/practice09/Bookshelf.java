package practice09;

public class Bookshelf {
    private final String genre;
    private final BookItem[] books;
    private int bookCount;

    public Bookshelf(String genre, int capacity) {
        this.genre = (genre == null || genre.isBlank()) ? "Загальна" : genre.trim();
        this.books = new BookItem[Math.max(1, capacity)];
        this.bookCount = 0;
    }

    public boolean putBook(BookItem book) {
        if (book == null || bookCount >= books.length) {
            return false;
        }
        books[bookCount++] = book;
        return true;
    }

    public BookItem findLongestBook() {
        if (bookCount == 0) {
            return null;
        }
        BookItem longest = books[0];
        for (int i = 1; i < bookCount; i++) {
            if (books[i].getPages() > longest.getPages()) {
                longest = books[i];
            }
        }
        return longest;
    }

    public int getTotalPagesOnShelf() {
        int totalPages = 0;
        for (int i = 0; i < bookCount; i++) {
            totalPages += books[i].getPages();
        }
        return totalPages;
    }

    public String getGenre() {
        return genre;
    }

    public int getBookCount() {
        return bookCount;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bookshelf{genre='");
        sb.append(genre).append("', count=").append(bookCount).append("/")
                .append(books.length).append(", totalPages=").append(getTotalPagesOnShelf())
                .append(", books=[");
        for (int i = 0; i < bookCount; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(books[i].getTitle()).append(" (").append(books[i].getPages()).append(" с.)");
        }
        sb.append("]}");
        return sb.toString();
    }
}
