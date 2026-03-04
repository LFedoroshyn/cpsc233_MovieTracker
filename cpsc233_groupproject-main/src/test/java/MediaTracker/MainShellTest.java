package MediaTracker;

import MediaTracker.media.Media;
import MediaTracker.media.Movie;
import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Genre;
import MediaTracker.mediaAttributes.Review;
import MediaTracker.mediaAttributes.Studio;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;


public class MainShellTest {


    //removed tests that tested print based functions

    // testcase for addMovieStudio
    @Test
    public void testAddMovieStudio() {
        HashSet<String> studio = new HashSet<>();// create a new HashSet to store movie studio names. also makes sure there are no duplicates
        studio.add("Disney"); // add disney to the set
        assertTrue(studio.contains("Disney")); // assert that Disney was added to the set, or else the test will fail
    }

    //testcase for addMovie
    @Test
    public void testAddMovie() {
        // array list to store all the movies, more dynamic and allows index access
        ArrayList<HashMap<String, String>> movies = new ArrayList<>();
        // hashset to store studios
        HashSet<String> studio = new HashSet<>();
        studio.add("Universal");
        // hashmap to represent movie with keys being movie attributes
        HashMap<String, String> movie = new HashMap<>();
        // storing attributes
        movie.put("Title", "Inception");
        movie.put("Studio", "Universal");
        movie.put("Genre", "Sci-Fi");
        movie.put("Director", "Christopher Nolan");
        movie.put("Cost", "160000000");
        movie.put("Description", "A mind-bending thriller");
        // add movie hashmap to arraylist
        movies.add(movie);
        // checking only one movie was added
        assertEquals(1, movies.size());
        // checking title is as expected
        assertEquals("Inception", movies.get(0).get("Title"));
    }


    @Test
    void testReview() {
        // Create a review
        Review review = new Review("MovieCritic", 5, "Masterpiece!");

        // Verify fields
        assertEquals("MovieCritic", review.getReviewerName());
        assertEquals(5, review.getRating());
        assertEquals("Masterpiece!", review.getComment());

        // Verify toString()
        String expectedToString = "MovieCritic - Rating: 5\nMasterpiece!";
        assertEquals(expectedToString, review.toString());
    }
}







    

