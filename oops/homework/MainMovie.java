class Movie {
    private String movieName;
    private int movieId;
    private double movieRating;

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
    public String getMovieName() {
        return movieName;
    }
    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }
    public int getMovieId() {
        return movieId;
    }
    public void setMovieRating(double movieRating) {
        this.movieRating = movieRating;
    }
    public double getMovieRating() {
        return movieRating;
    }
}
public class MainMovie {
    public static void main(String[] args) {
        Movie movie1 = new Movie();
        movie1.setMovieName("Jananayagan");
        movie1.setMovieId(5678);
        movie1.setMovieRating(8.8);

        System.out.println("Movie Name: " + movie1.getMovieName());
        System.out.println("Movie ID: " + movie1.getMovieId());
        System.out.println("Movie Rating: " + movie1.getMovieRating());
    }
}
