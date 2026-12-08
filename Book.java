package lab2;

public class Book {
    private String author;
    private String title;

    public Book(String author, String title) {
        this.author = author;
        this.title = title;
        
    }

    public String getAuthor() {
        return this.author;
    }

    public String getTitle() {
        return this.title;
    }

    public String toString() {
        return "";
    }

    public int getShelf() {
        return 0;
    }

    public String getCloset() {
        return "";
    }

    public int getFloor() {
        return 0;
    }

    public String toSrting() {
        return this.getAuthor() + ", " + this.getTitle();
    }
}
