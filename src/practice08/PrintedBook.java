package practice08;

public class PrintedBook extends Publication {
    private int pageCount;
    private String coverType;

    public PrintedBook(String title, String author, int releaseYear, int pageCount, String coverType) {
        super(title, author, releaseYear);
        this.pageCount = Math.max(1, pageCount);
        this.coverType = coverType;
    }

    public int getPageCount() {
        return pageCount;
    }

    public String getCoverType() {
        return coverType;
    }

    @Override
    public String toString() {
        return "PrintedBook{" + super.toString() +
                ", pageCount=" + pageCount + ", coverType='" + coverType + "'}";
    }
}
