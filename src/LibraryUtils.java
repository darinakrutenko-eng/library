import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class LibraryUtils {
    static int totalBooks(Library library) {
        int count = 0;
        for (int i = 0; i <= library.getAllBooks().size() - 1; i++) {
            count++;
        }
        System.out.println(count);
        return count;
    }
    static int borrowedBooksCount(Library library) {
        int count = 0;
        for (int i = 0; i <= library.getBorrowedBooks().size() - 1; i++ ){
            count++;
        }
        System.out.println(count);
        return count;
    }
    static Reader topReader(Library library) {
        long theHighestNumber = 0;
        long count = 0;
        Reader topReader = null;
        for (long i = 0; i <= library.getAllReaders().size() - 1; i++) {
            count = library.findReader(i).getBorrowedBooks().size();
            if (count > theHighestNumber) {
                theHighestNumber = count;
                topReader = library.findReader(i);
            }
        }
        System.out.println(topReader);
        return topReader;

    }
    static Book mostBorrowedBook(Library library) {
        long count = 0;
        long theHighestNumber = 0;
        Book book = null;
        for (long i = 0; i <= library.getAllBooks().size() - 1; i++) {
            count = library.findBook(i).getBorrowCount();
            if (count > theHighestNumber) {
                theHighestNumber = count;
                book = library.findBook(i);
            }
        }
        System.out.println(book);
        return book;
    }

    static void printBookInfo(Book book) {
        System.out.println(book.getInfo());
        book.getInfo();
    }

    static void printAllBooks(Library library) {
        System.out.println(library.getAllBooks());
    }

    static List<Book> top3PopularBooks(Library library) {
        List<Book> top3 = library.getAllBooks().values()
                .stream()
                .sorted(Comparator
                        .comparingLong(Book::getBorrowCount)
                        .reversed())
                .limit(3)
                .toList();
        System.out.println(top3);
        return top3;
    }
    public static List<Reader> readersThatHave3Books(Library library) {
        List<Reader> readersWith3books = library.getAllReaders()
                .values()
                .stream()
                .sorted(Comparator.comparing(reader -> reader.getBorrowedBooks().size()))
                .limit(3)
                .toList();
        return readersWith3books;
    }
}
