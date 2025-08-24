package library;

public class Manuscript implements Media {
    private String title;
    private String author;
    private boolean isAvailable;
    
    public Manuscript(String title, String author) {
        this.isAvailable = true;
        this.title = title;
        this.author = author;

    }

     public String getAuthor() {
        return this.author;
    }

    public String getTitle() {
        return this.title;
    }

    public String toString() {
        return this.title + " by " + this.author
            + " [" + (this.isAvailable ? "available" : "checked out") + "]";
    }

    public boolean checkOut() {
            return false;
    }
    

    public boolean checkIn() {
        if(this.isAvailable) {
            return false;
        } else {
            this.isAvailable = true;
            return this.isAvailable;
        }

}
}

