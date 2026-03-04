package MediaTracker.mediaAttributes;

public class Review {
    private final String reviewerName;
    private final int rating; // Typically 1-5 or 1-10
    private final String comment;

    /**
     * Creates a new review
     * @param reviewerName name of the reviewer
     * @param rating numerical rating (scale depends on your system)
     * @param comment text review/comment
     */
    public Review(String reviewerName, int rating, String comment) {
        this.reviewerName = reviewerName;
        this.rating = rating;
        this.comment = comment;
            /*Example implementation:
            Review review1 = new Review("Movie Reviewr 1 ", 10, "A Great Movie Must Watch!");
     */
    }

    /**
     * Get reviewer name
     * @return name of the reviewer
     */
    public String getReviewerName() {
        return reviewerName;
    }

    /**
     * Get rating
     * @return numerical rating
     */
    public int getRating() {
        return rating;
    }

    /**
     * Get comment
     * @return text review/comment
     */
    public String getComment() {
        return comment;
    }

    @Override
    public String toString() {
        return reviewerName + " - Rating: " + rating + "\n" + comment;
    }


}