package HekmaLaibrary;

public class Book extends LibraryItem {
    private String author ;

    public Book(int catalogueId, String title , String author) {
        super(catalogueId, title, "Book", 0.5 );
        if (author == null ){
            throw new IllegalArgumentException("invalid author");
        }
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
    @Override
    public  String getExtraDetail (){
        return getAuthor();
    }

}
