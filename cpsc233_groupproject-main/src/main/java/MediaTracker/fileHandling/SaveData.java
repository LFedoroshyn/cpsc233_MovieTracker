package MediaTracker.fileHandling;


import MediaTracker.MainShell;
import MediaTracker.media.Media;
import MediaTracker.media.Movie;
import MediaTracker.media.Television;
import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Review;
import MediaTracker.mediaAttributes.Studio;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Writes movie, movie review, studio and director data to a txt file
 */
public class SaveData {

    private static final Scanner scanner = new Scanner(System.in);
    /**
     * method to write over MediaTracker.txt
     */
    public static boolean Save(File file){
        try {
            FileWriter writer = new FileWriter(file);

            ArrayList<Media> allMedias = MainShell.getAllMedias();
            ArrayList<Studio> allStudios = MainShell.getAllStudios();
            ArrayList<Director> allDirectors = MainShell.getAllDirectors();

            StringBuilder myString;


            if (!(allMedias==null)) {
                for (Media media : allMedias) {
                    myString = new StringBuilder();
                    if(media instanceof  Movie){
                        myString.append("Movie").append((","));
                    } else if (media instanceof Television) {
                        myString.append("Show").append((","));
                    }
                    myString.append(media.getTitle()).append(",");
                    myString.append(media.getStudio().getName()).append(",");
                    myString.append(media.getDirector().getName()).append(",");
                    myString.append(media.getGenre()).append(",");
                    myString.append(media.getCost()).append(",");
                    myString.append(media.getRevenue()).append(",");
                    myString.append(media.getDescription()).append(",");
                    if (media instanceof Movie) {
                        myString.append(((Movie) media).getRuntime()).append(",");
                        myString.append(((Movie) media).getTimeInTheatres()).append(",");
                    } else if (media instanceof Television) {
                        myString.append(((Television) media).getNumberOfEpisodes()).append(",");
                        myString.append(((Television) media).getNumberOfSeasons()).append(",");

                    }
                    if (!(media.getReviews().isEmpty())) {
                        for (Review review : media.getReviews()) {
                            myString.append(review.getReviewerName()).append(",");
                            myString.append(review.getRating()).append(",");
                            myString.append(review.getComment()).append(",");
                        }
                    }

                    writer.write(myString + "\n");
                }
            }

            if (!(allDirectors==null)) { //since directors and studios are saved already if they are linked to a media project, this just saves directors and studios with no projects
                for (Director director : allDirectors) {
                    if (director.getMedias().isEmpty()) {
                        writer.write("Director," +director.getName()+"\n");
                    }
                }
            }
            if (!(allStudios==null)) {
                for (Studio studio : allStudios) {
                    if (studio.getMedias().isEmpty()) {
                        writer.write("Studio," +studio.getName()+"\n");
                    }
                }
            }

            writer.close();
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}
