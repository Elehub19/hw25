public class Book {
    private Author author;
    private String title;
    private int publicYear;


    public Book(Author author, String title, int publicYear) {
        this.author = author;
        this.title = title;
        this.publicYear = publicYear;
    }

    public Author getAuthor() {
        return this.author;
    }

    public String getTitle() {
        return this.title;
    }

    public int getPublicYear() {
        return this.publicYear;
    }

    public void setPublicYear(int publicYear) {
        this.publicYear = publicYear;
    }

}