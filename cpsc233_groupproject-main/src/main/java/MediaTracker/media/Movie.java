package MediaTracker.media;

import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Genre;
import MediaTracker.mediaAttributes.Studio;

public class Movie extends Media{
    private int runtime; // duration of movie in minutes
    private int timeInTheatres; // number of weeks movie has been shown in theatres
    /**
     * Movie Constructor, defines variables
     * @param title movies title
     * @param studio studio that produced movie
     * @param director person that directed movie
     * @param genre movies genre
     * @param cost price of movies production
     * @param revenue money made by the movie so far
     * @param description synopsis of the movie
     * @param runtime The duration of the movie in minutes
     * @param timeInTheatres The number of weeks the movie has been shown in theatres
     */
    public Movie(String title, Studio studio, Director director, Genre genre, Double cost, Double revenue, String description, int runtime, int timeInTheatres) {
        super(title, studio, director,genre, cost,revenue,description); // call parent class constructor to initialize attributes
        this.runtime = runtime; // initialize runtime
        this.timeInTheatres = timeInTheatres; // initialize time in theatres
    }
    /**
     * Get the runtime of the movie
     * @return runtime of the movie in minutes
     */
    public int getRuntime() {
        return runtime;
    }

    /**
     * Set the runtime of the movie
     * @param runtime duration of the movie in minutes
     */
    public void setRuntime(int runtime) {
        this.runtime = runtime;
    }

    /**
     * Get the number of weeks the movie has been in theatres
     * @return weeks in theatres
     */
    public int getTimeInTheatres() {
        return timeInTheatres;
    }

    /**
     * Set the number of weeks the movie has been in theatres
     * @param timeInTheatres weeks in theatres
     */
    public void setTimeInTheatres(int timeInTheatres) {
        this.timeInTheatres = timeInTheatres;
    }


    /**
     * Compares two objects for equivalence of internal data
     * @param object object being compared for equivalence
     * @return true iff the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if(object != null){
            if (getClass() == object.getClass()) {
                Movie other = (Movie) object;
                if(this.title.equals(other.title)
                        && this.studio.equals(other.studio)
                        && this.director.equals(other.director)
                        && this.genre.equals(other.genre)
                        && this.cost.equals(other.cost)
                        && this.revenue.equals(other.revenue)
                        && this.description.equals(other.description)
                        && this.reviews.equals(other.reviews)
                        && this.runtime == other.runtime
                        && this.timeInTheatres == other.timeInTheatres){
                    return true;
                }

            }
        }
        return false;
    }

    /**
     * String representation of the movie
     * @return String containing all details of the movie
     */
    @Override
    public String toLongString() {
        return super.toLongString() + "Runtime: " + runtime + " minutes\nTime in Theatres: " + timeInTheatres + " weeks";
    }
}

