public enum ErrorCode {

    READER_NOT_FOUND("Reader not founded", 404),
    AUTHOR_NOT_FOUND("Author not found",404),
    READER_HAS_BOOKS("HAs books",400),
    BOOK_IS_USED("Book already borrowed",400),
    BOOK_LIMIT("You already have the biggest amount of books",400),
    BOOK_NOT_BORROWED("book not founded",400),
    BOOK_NOT_FOUNDED("Book not founded", 404);


    private String message;
    private int code;


    ErrorCode(String message, int code) {
        this.message = message;
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
    }
