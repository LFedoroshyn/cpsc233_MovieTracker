package MediaTracker.media;

import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Genre;
import MediaTracker.mediaAttributes.Studio;

public class Television extends Media{
    private int numberOfEpisodes;
    private int numberOfSeasons;
    /**
     * Television Constructor, defines variables
     * @param title shows title
     * @param studio studio that produced show
     * @param director person that directed show
     * @param genre shows genre
     * @param cost price of shows production
     * @param revenue money made by the show so far
     * @param description synopsis of the show
     * @param numberOfEpisodes The total number of episodes in the show
     * @param numberOfSeasons The total number of seasons in the show
     *
     */
    public Television(String title, Studio studio, Director director, Genre genre, Double cost, Double revenue, String description, int numberOfEpisodes, int numberOfSeasons){
        super(title, studio, director,genre, cost,revenue,description); // call parent class constructor to initialize attributes
        this.numberOfEpisodes = numberOfEpisodes; // initialize numberOfEpisodes
        this.numberOfSeasons = numberOfSeasons; // initialize numberOfSeasons
    }

    /**
     * Get the total number of episodes in the show
     * @return Number of episodes
     */
    public int getNumberOfEpisodes() {
        return numberOfEpisodes;
    }

    /**
     * Set the total number of episodes in the show
     * @param numberOfEpisodes Number of episodes to be set
     */
    public void setNumberOfEpisodes(int numberOfEpisodes) {
        this.numberOfEpisodes = numberOfEpisodes;
    }

    /**
     * Get the total number of seasons in the show
     * @return Number of seasons
     */
    public int getNumberOfSeasons() {
        return numberOfSeasons;
    }

    /**
     * Set the total number of seasons in the show
     * @param numberOfSeasons Number of seasons to be set
     */
    public void setNumberOfSeasons(int numberOfSeasons) {
        this.numberOfSeasons = numberOfSeasons;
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
                Television other = (Television) object;
                if(this.title.equals(other.title)
                        && this.studio.equals(other.studio)
                        && this.director.equals(other.director)
                        && this.genre.equals(other.genre)
                        && this.cost.equals(other.cost)
                        && this.revenue.equals(other.revenue)
                        && this.description.equals(other.description)
                        && this.reviews.equals(other.reviews)
                        && this.numberOfEpisodes == other.numberOfEpisodes
                        && this.numberOfSeasons == other.numberOfSeasons){
                    return true;
                }

            }
        }
        return false;
    }

    /**
     * String representation of the television show
     * @return All details of the television show
     */
    @Override
    public String toLongString() {
        return super.toLongString() + "Number of Episodes: " + numberOfEpisodes + "\nNumber of Seasons: " + numberOfSeasons;
    }
}
