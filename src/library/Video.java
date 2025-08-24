package library;

public class Video implements Media {
    private String title;
    private String director;
    private int numberOfCopies;
    private final int totalCopies;

public Video(String title, String director, int numberOfCopies) {
    this.title = title;
    this.director = director;
    this.numberOfCopies = numberOfCopies;
    this.totalCopies = numberOfCopies;

}

public int getCopies() {
    return numberOfCopies;
}
@Override
public boolean checkOut() {
    if (numberOfCopies > 0) {
        numberOfCopies -= 1;
        return true;
    }
    else {
        return false;
    }
}
@Override
public boolean checkIn() {
if (numberOfCopies < totalCopies) {
    numberOfCopies+=1;
    return true;
}
else {
    return false;
}
}

public String toString() {
    return title + director + numberOfCopies;
}

public String getTitle() {
    return title;
}


    
}
