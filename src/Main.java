void main() {
    Reader reader1 = new Reader("Dar");
    Reader reader2 = new Reader("Ann");
    Reader reader3 = new Reader("John");
    Book book1 = new Book("Adventures", "May March",  1989);
    Book book2 = new Book("Science", "Andri Cry", 2006);
    Book book3 = new Book("Math","Ister",2012);
    Book book4 = new Book("The lion, the mermaid and the bird","Dmitryi Iemeth",2019);
    Author author = new Author("May March");
    Author author1 = new Author("Andri Cry");
    Library library = new Library();
    library.addBook(0,book1);
    library.addBook(1,book2);
    library.addBook(0,book3);
    library.addBook(0,book4);
    library.addReader(reader1);
    library.addReader(reader2);
    library.addReader(reader3);
    library.addAuthor(author);
    library.addAuthor(author1);
    library.getAllBooks();
    library.getAllReaders();
    library.getBorrowedBooks();
    library.borrowBook(0,2);
    library.borrowBook(0,3);
    library.returnBook(0,2);
    library.borrowBook(1,2);


    LibraryUtils.printAllBooks(library);
    LibraryUtils.borrowedBooksCount(library);
    LibraryUtils.mostBorrowedBook(library);
    LibraryUtils.printBookInfo(book2);
    LibraryUtils.topReader(library);
    library.getReaderBooks(0);
    LibraryUtils.totalBooks(library);
    library.getAuthorBooks(1);
    library.getAllAuthors();
    library.getAuthorBooks(0);
    LibraryUtils.top3PopularBooks(library);
    LibraryUtils.topReader(library);







}