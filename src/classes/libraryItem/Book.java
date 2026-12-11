package classes.libraryItem;

public class Book extends  LibraryItem{
    private String author;

    public Book(int catalogueID, String title,String author) {
        super(catalogueID, title, Book.class.getSimpleName(), 0.5);
        setAuthor(author);
    }

    public void setAuthor(String author) {
        if (!author.isBlank()){
        this.author = author;
    }}

    public String getAuthor() {
        return author;
    }

    @Override
    public String getExtraDetail() {
        return "Author : "+getAuthor();
    }
}
