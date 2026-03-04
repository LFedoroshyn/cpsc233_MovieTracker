package MediaTracker.media;

import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Genre;
import MediaTracker.mediaAttributes.Review;
import MediaTracker.mediaAttributes.Studio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


/**
 * Objects cannot directly be media, they will exist as movies or television, which inherit from Media
 */
public abstract class Media implements Comparable<Media> {
    //declare variables

    /**
     * Media has a title to refer it by
     */
    protected final String title;

    /**
     * Price of the media to create
     */
    protected final Double cost;

    /**
     * Studio that created media
     */
    protected final Studio studio;
    /**
     * Person that directed the media
     */
    protected final Director director;

    /**
     * Money made by the media
     */
    protected Double revenue = 0.00;

    /**
     * Synopsis/description of the media
     */
    protected final String description;

    /**
     * genre of the media
     */
    protected final Genre genre;

    /**
     * Media Constructor, defines variables
     * @param title medias title
     * @param studio studio that produced media
     * @param director person that directed media
     * @param genre medias genre
     * @param cost price of media's production
     * @param revenue money made by the media so far
     * @param description synopsis of the media
     */
    protected Media(String title, Studio studio, Director director, Genre genre, Double cost, Double revenue, String description){
        this.title = title;
        this.studio = studio;
        this.director = director;
        this.genre = genre;
        this.cost = cost;
        this.revenue = revenue;
        this.description = description;
        studio.addMedia(this);
        director.addMedia(this);
    }

    /**
     * get title
     * @return title of media
     */
    public String getTitle() {
        return title;
    }

    /**
     * get description
     * @return description of media
     */
    public String getDescription() {
        return description;
    }

    /**
     * get genre
     * @return genre of media
     */
    public Genre getGenre() {
        return genre;
    }

    /**
     * get cost
     * @return cost of media
     */
    public Double getCost() {
        return cost;
    }

    /**
     * get revenue
     * @return revenue of media
     */
    public Double getRevenue() {
        return revenue;
    }

    /**
     * get profit
     * @return revenue minus cost
     */
    public Double getProfit() {
        return revenue-cost;
    }

    /**
     * checks if media was profitable
     * @return true if media was profitable, false otherwise
     */
    public boolean isProfitable(){
        return getProfit() > 0;
    }

    /**
     * add revenue | adds new revenue to old revenue
     * @param newRevenue new revenue the media has made since the last data update
     */
    public void addRevenue(Double newRevenue) {
        this.revenue += newRevenue;
    }

    /**
     * get director
     * @return director of media
     */
    public Director getDirector() {
        return director;
    }

    /**
     * get studio
     * @return studio that produced the media
     */
    public Studio getStudio() {
        return studio;
    }



    // Add this field to store reviews
    protected final List<Review> reviews = new ArrayList<>();

    /**
     * gets the average rating of the project
     * @return the average rating
     */
    public int getAverageRating() {

        int combinedRating = 0;
        for (Review review: reviews) {
            combinedRating += review.getRating();
        }
        if(!(reviews.isEmpty())) {
            return combinedRating / reviews.size();
        } else {
            return 0;
        }

    }

// Add these methods where the TODOs are
    /**
     * Get all reviews for this media
     * @return list of reviews (unmodifiable for encapsulation)
     */
    public List<Review> getReviews() {
        return List.copyOf(reviews); //
    }

    /**
     * Add a new review to this media
     * @param review the review to add
     */
    public void addReview(Review review) {
        if (review != null) {
            reviews.add(review); //Adds the review to the list
        }
    }

    /**
     * String name of the media
     * @return "title"
     */
    @Override
    public String toString(){
        return getTitle();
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
                Media other = (Media) object;
                if(this.title.equals(other.title)
                        && this.studio.equals(other.studio)
                        && this.director.equals(other.director)
                        && this.genre.equals(other.genre)
                        && this.cost.equals(other.cost)
                        && this.revenue.equals(other.revenue)
                        && this.description.equals(other.description)){
                    return true;
                }

            }
        }
        return false;
    }

    /**
     * Compares two media projects and sorts based on name (to sort alphabetically)
     * @param otherMedia the object to be compared.
     * @return negative if the media should be before, or positive if media should be after
     */
    @Override
    public int compareTo(Media otherMedia){
        return this.title.compareTo(otherMedia.title);

    }

    /**
     * String version of media
     * @return "Title, Directorname, Studioname, Genre, Cost, Revenue, Profit, Description"
     */
    public String toLongString() {
        String string = "";
        string = string + "Title: " + title + "\n";
        string = string + "Director: " + director.getName() + "\n";
        string = string + "Studio: " + studio.getName() + "\n";
        string = string + "Projects Genre: " + genre.toString() + "\n";
        string = string + "Cost of Project: " + cost + "\n";
        string = string + "Projects Revenue: " + revenue + "\n";
        string = string + "Projects Profit: " + getProfit() + "\n";
        string = string + "Synopsis; " + description + "\n";
        if (!reviews.isEmpty()) {
            string = string + "Reviews;\n";
            for (Review review : reviews) {
                string = string + "\treviewer: " + review.getReviewerName() + "\n";
                string = string + "\t\trating: " + review.getRating() + "\n";
                string = string + "\t\t" + review.getComment() + "\n\n";
            }
        }
        return string;
    }
}
