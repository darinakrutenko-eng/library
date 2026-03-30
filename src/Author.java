public class Author {
    private String name;
    private long authorId;
    private int age;

    Author(String name) {
        this.name = name;
        this.authorId = Identifiers.authorID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(long authorId) {
        this.authorId = authorId;
    }


    @Override
    public String toString() {
        return "Author{" +
                "name='" + name + '\'' +
                ", authorId=" + authorId +
                '}';
    }
}
