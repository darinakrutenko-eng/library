public class LibraryException extends RuntimeException {

    private final int code;
        LibraryException(ErrorCode errorCode) {
            super(errorCode.getMessage());
            this.code = errorCode.getCode();
        }

    public int getCode() {
        return code;
    }

}
