import java.util.ArrayList;

public class MovieManager<T> {
    private ArrayList<T> movies;

    public MovieManager() {
        this.movies = new ArrayList<>();
    }

    public void add(T movie) {
        movies.add(movie);
    }

    public boolean removeById(int id) {
        for (int i = 0; i < movies.size(); i++) {
            T item = movies.get(i);
            if (item instanceof Movie movie && movie.getId() == id) {
                movies.remove(i);
                return true;
            }
        }
        return false;
    }

    public Movie findById(int id) {
        for (T item : movies) {
            if (item instanceof Movie movie && movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    public Movie findByTitle(String title) {
        for (T item : movies) {
            if (item instanceof Movie movie && movie.getTitle().equalsIgnoreCase(title.trim())) {
                return movie;
            }
        }
        return null;
    }

    public ArrayList<Movie> filterByRating(double minRating) {
        ArrayList<Movie> result = new ArrayList<>();
        for (T item : movies) {
            if (item instanceof Movie movie && movie.getRating() > minRating) {
                result.add(movie);
            }
        }
        return result;
    }

    public ArrayList<T> getAll() {
        return movies;
    }

    public boolean isEmpty() {
        return movies.isEmpty();
    }
}
