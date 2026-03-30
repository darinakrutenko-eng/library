public final class Identifiers {
    public static Long readerID = 1L;
    public static Long bookID = 1L;
    public static Long authorID = 1L;

    private Identifiers() {

    }
    public static Long generateBookId() {
        return bookID++;
    }
    public static Long generateReaderId() {
        return readerID++;
    }
    public static Long authorId() {
        return authorID++;
    }

}
