public class Book {
    private String title;
    private Author author;
    private int year;
    private boolean isBorrowed;
    private Reader borrowedBy;
    private int borrowCount;
    private Long id;

    public Book(String title,int year,Author author) {
        this.title = title;
        this.year = year;
        this.id = Identifiers.generateBookId();
        this.author = author;
    }


    void borrow(Reader reader) {
        if(isBorrowed) {
            throw new LibraryException(ErrorCode.BOOK_IS_USED);
        }

        isBorrowed = true;
        borrowCount ++;
        borrowedBy = reader;

    }

    void returnBack() {
        if(!isBorrowed) {
            throw new LibraryException(ErrorCode.BOOK_NOT_BORROWED);
        }
        isBorrowed = false;
        borrowedBy = null;
    }

    boolean isItBorrowed() {
        return isBorrowed;
    }

    Reader getBorrowedBy(Reader reader) {
        return reader;
    }

    public String getInfo() {
        return toString();
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    public Reader getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(Reader borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", isBorrowed=" + isBorrowed +
                ", borrowedBy=" + borrowedBy +
                ", borrowCount=" + borrowCount +
                ", id=" + id +
                '}';
    }
}
