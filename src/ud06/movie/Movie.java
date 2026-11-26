package ud06.movie;

public class Movie implements Comparable<Movie> {
    private double rating;
    private String name;
    private int year;

    public Movie(String name, int year, double rating) {
        this.rating = rating;
        this.name = name;
        this.year = year;
    }

    public double getRating() {
        return rating;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return name + ": " + year + ", " + rating;
    }

    @Override
    public int compareTo(Movie m) {
        return this.year - m.year;
    }
}
