package practice07;

public class LibraryCatalog {
    private BookItem[] books;
    private int size;

    public LibraryCatalog(int capacity) {
        this.books = new BookItem[Math.max(0, capacity)];
        this.size = 0;
    }

    public void addBook(BookItem book) {
        if (book == null || size >= books.length) {
            return;
        }
        books[size++] = book;
    }

    public BookItem findBookByTitle(String title) {
        if (title == null) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            if (books[i] != null && title.equals(books[i].getTitle())) {
                return books[i];
            }
        }
        return null;
    }

    public boolean borrowBook(String title) {
        BookItem book = findBookByTitle(title);
        if (book == null) {
            return false;
        }
        return book.borrowBook();
    }

    public void printCatalog() {
        System.out.println("Каталог бібліотеки (" + size + "/" + books.length + "):");
        for (int i = 0; i < size; i++) {
            if (books[i] != null) {
                books[i].printBook();
            }
        }
    }
}
