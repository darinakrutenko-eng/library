
import java.util.ArrayList;
import java.util.List;

public class Reader {
    private String name;
    private long id;
    private List<Book> borrowedBooks = new ArrayList<>();
    private int totalBooks;

    public Reader(String name) {
        this.name = name;
        this.id = Identifiers.readerID++;
    }

    void borrowBook(Book book) {
        if (borrowedBooks.size() >= 3) {
            throw new LibraryException(ErrorCode.BOOK_LIMIT);
        }
            borrowedBooks.add(book);
            totalBooks++;

    }

    void returnBook(Book book) {
        borrowedBooks.remove(book);
    }


    public String getInfo() {
        return toString();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    @Override
    public String toString() {
        return "Reader{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
