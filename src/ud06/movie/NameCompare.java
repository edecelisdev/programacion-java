package ud06.movie;

import java.util.Comparator;

public class NameCompare implements Comparator<Movie> {

    public int compare(Movie m1, Movie m2) {
        return m1.getName().compareToIgnoreCase(m2.getName());
    }
}
