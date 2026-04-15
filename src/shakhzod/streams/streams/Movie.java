package shakhzod.streams;

public class Movie {
    String title;
    int likes;
    int year;
    private Genre genre;

    public Movie(String title, int likes, int year, Genre genre) {
        this.title = title;
        this.likes = likes;
        this.year = year;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public int getLikes() {
        return likes;
    }
    
    public int getYear() {
        return year;
    }

    public Genre getGenre() {
        return genre;
    }
}
