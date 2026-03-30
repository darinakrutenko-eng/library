import javax.swing.*;
import java.util.*;

public class Library {
    private Map<Long,Book> bookMap = new HashMap<>();
    private Map<Long,Reader> readerMap = new HashMap<>();
    private Map<Long,List<Book>> authorMapPlusBooks = new HashMap<>();
    private Map<Long,List<BorrowRecord>> borrowHistoryMap = new HashMap<>();

    void addBook(long idOfAuthor,Book book) {
        bookMap.put(book.getId(), book);
        authorMapPlusBooks.computeIfAbsent(idOfAuthor,k -> new ArrayList<Book>()).add(book);
    }

    void removeBook(Book book) {
        if (book.isBorrowed() == false) {
            bookMap.remove(book.getId());
            authorMapPlusBooks.values().stream().filter(el -> el.remove(book));
        } else {
            throw new LibraryException(ErrorCode.BOOK_IS_USED);
        }
    }

    void addReader(Reader reader) {
        readerMap.put(reader.getId(),reader);
    }

    void removeReader(Reader reader) {
        if (!reader.getBorrowedBooks().isEmpty()){
            throw new LibraryException(ErrorCode.READER_HAS_BOOKS);
       }
        readerMap.remove(reader.getId());
    }


    void addAuthor(Author author) {
        authorMapPlusBooks.computeIfAbsent(author.getAuthorId(), k -> new ArrayList<>());
    }
    void removeAuthor(Author author) {
        authorMapPlusBooks.remove(author.getAuthorId());
    }

    Book findBook(long id) {
        Book book = bookMap.get(id);
        if (Objects.isNull(book)) {
            throw new LibraryException(ErrorCode.BOOK_NOT_FOUNDED);
        }
        return book;
    }

    Reader findReader(long id) {
        Reader reader = readerMap.get(id);
        if (Objects.isNull(reader)) {
            throw new LibraryException(ErrorCode.READER_NOT_FOUND);
        } return reader;
    }

//    Author findAuthor(long id) {
//        return authorMapPlusBooks.get(id);
//    }

    void borrowBook(long readerId, long bookId) {
        Reader reader = findReader(readerId);
        Book book = findBook(bookId);
        if (book.isBorrowed()) {
            throw new LibraryException(ErrorCode.BOOK_IS_USED);
        }
        reader.borrowBook(book);
        book.borrow(reader);
    }
//    boolean putBookToAuthor(long authorId, long bookId) {
//        authorMapPlusBooks.put(authorId,findBook(bookId));
//        return true;
//    }
//
//    void deleteBooksFromAuthor(long authorId, long bookId) {
//        findAuthor(authorId).deleteBook(findBook(bookId));
//    }

    void returnBook(long readerId, long bookId) {
        Reader reader = findReader(readerId);
        Book book = findBook(bookId);
        if (book.getBorrowedBy().getId() == readerId){
        reader.returnBook(book);
        book.returnBack();
        } else {
            throw new LibraryException(ErrorCode.BOOK_NOT_BORROWED);
        }
    }

    Map<Long,Book> getAllBooks() {
        if (bookMap != null) {
        return bookMap;
        } else {
            throw new LibraryException(ErrorCode.BOOK_NOT_FOUNDED);
        }
    }
    Map<Long,Reader> getAllReaders() {
        if (readerMap != null) {
        return readerMap;
        } else {
            throw new LibraryException(ErrorCode.READER_NOT_FOUND);
        }
    }
    Map<Long, List<Book>> getAllAuthors() {
        if (authorMapPlusBooks != null) {
            System.out.println(authorMapPlusBooks);
            return authorMapPlusBooks;
        } else {
            throw new LibraryException(ErrorCode.AUTHOR_NOT_FOUND);
        }
    }
    List<Book> getBorrowedBooks() {
        List<Book> borrowedBooks = bookMap.values().stream()
                .filter(book -> book.isItBorrowed() == true)
                .toList();
        if (borrowedBooks != null) {
        System.out.println(borrowedBooks);
        return borrowedBooks;
        } else {
            throw new LibraryException(ErrorCode.BOOK_NOT_FOUNDED);
        }
    }
    List<Book> getReaderBooks(long readerId) {
        List<Book> borrowedBooksofReader = findReader(readerId).getBorrowedBooks();
        System.out.println(borrowedBooksofReader);
            return borrowedBooksofReader;
    }
    List<Book> getAuthorBooks(long authorId) {
        System.out.println(authorMapPlusBooks.get(authorId));
        return authorMapPlusBooks.get(authorId);
    }
}
