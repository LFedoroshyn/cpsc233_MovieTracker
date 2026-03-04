package MediaTracker.mediaAttributes;


/**
 * Enumeration of media genres used by the program
 */
public enum Genre {
    ACTION("Action"), ADVENTURE("Adventure"), COMEDY("Comedy"), DRAMA("Drama"), HORROR("Horror"),
    THRILLER("Thriller"), MYSTERY("Mystery"), SCIFI("Sci-Fi"), FANTASY("Fantasy"), ROMANCE("Romance"),
    CRIME("Crime"), WESTERN("Western"), MUSICAL("Musical"), ANIMATION("Animation"), DOCUMENTARY("Documentary"),
    HISTORICAL("Historical"), WAR("War"), SPORTS("Sports"), SUPERHERO("Superhero"), FAMILY("Family");

    /**
     * the genre used by a media
     */
    private final String genre;

    /**
     * Constructor enum to store the genre
     * @param genre The genre to be stored
     */
    Genre(String genre) {
        this.genre = genre;
    }

    /**
     * The genre for the media
     * @return genre for the media
     */
    public String getGenre() {
        return genre;
    }
}
