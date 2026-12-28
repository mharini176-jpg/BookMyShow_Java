
import java.io.Serializable;

public class Movie implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private String genre;
    private int duration;

    // Constructor
    public Movie(int id, String title, String genre, int duration) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Display movie details
    @Override
    public String toString() {
        return "Movie [id=" + id + ", title=" + title +
               ", genre=" + genre + ", duration=" + duration + "]";
    }
}

