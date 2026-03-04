package MediaTracker.fileHandling;

import MediaTracker.MainShell;
import MediaTracker.media.Media;
import MediaTracker.media.Movie;
import MediaTracker.media.Television;
import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Genre;
import MediaTracker.mediaAttributes.Review;
import MediaTracker.mediaAttributes.Studio;

import java.io.File;
import java.util.Scanner;

public class LoadData {

    /**
     * loads data from a saved file and adds to the Main class data structures
     * reads all lines from the specified file at once, processes them line by line
     * and calls methods
     * @param file The name of the file to load from
     */
    public static boolean load(File file) {
        try {

            Scanner scanner = new Scanner(file);

            while(scanner.hasNextLine()) {

                String line = scanner.nextLine();

                String[] lineArray = line.split(",");

                if (lineArray[0].equals("Director")) {
                    String name = lineArray[1];
                    Director director = new Director(name);
                    boolean alreadyExists = false;
                    for (Director existingDirector : MainShell.getAllDirectors()){
                        if (director.equals(existingDirector)){
                            alreadyExists = true;
                        }
                    }
                    if (!alreadyExists) {
                        MainShell.addDirector(director);
                    }

                } else if (lineArray[0].equals("Studio")) {
                    String name = lineArray[1];
                    Studio studio = new Studio(name);
                    boolean alreadyExists = false;
                    for (Studio existingStudio : MainShell.getAllStudios()){
                        if (studio.equals(existingStudio)){
                            alreadyExists = true;
                        }
                    }
                    if (!alreadyExists) {
                        MainShell.addStudio(studio);
                    }

                } else {

                    String title = lineArray[1];

                    Studio studio = new Studio(lineArray[2]);
                    for (Studio existingStudio : MainShell.getAllStudios()) {
                        if (existingStudio.getName().equals(lineArray[2])) {
                            studio = existingStudio;
                        }
                    }
                    if (!(MainShell.getAllStudios().contains(studio))) {
                        MainShell.addStudio(studio);

                    }

                    Director director = new Director(lineArray[3]);
                    for (Director existingDirector : MainShell.getAllDirectors()) {
                        if (existingDirector.getName().equals(lineArray[3])) {
                            director = existingDirector;
                        }
                    }
                    if (!(MainShell.getAllDirectors().contains(director))) {
                        MainShell.addDirector(director);
                    }
                    Genre genre = Genre.valueOf(lineArray[4]);
                    Double cost = Double.parseDouble(lineArray[5]);
                    Double revenue = Double.parseDouble(lineArray[6]);
                    String description = lineArray[7];

                    Media media;
                    if (lineArray[0].equals("Movie")) {
                        int runtime = Integer.parseInt(lineArray[8]);
                        int timeInTheatres = Integer.parseInt(lineArray[9]);
                        media = new Movie(title, studio, director, genre, cost, revenue, description, runtime, timeInTheatres);
                        boolean alreadyExists = false;
                        for(Media otherMedia : MainShell.getAllMedias()){
                            if (media.equals(otherMedia)){
                                alreadyExists = true;
                            }
                        }
                        if (!alreadyExists) {
                            MainShell.addMedia(media);
                        }
                    } else {
                        int episodes = Integer.parseInt(lineArray[8]);
                        int seasons = Integer.parseInt(lineArray[9]);
                        media = new Television(title, studio, director, genre, cost, revenue, description, episodes, seasons);
                        boolean alreadyExists = false;
                        for(Media otherMedia : MainShell.getAllMedias()){
                            if (media.equals(otherMedia)){
                                alreadyExists = true;
                            }
                        }
                        if (!alreadyExists) {
                            MainShell.addMedia(media);
                        }
                    }


                    if (lineArray.length > 10) {
                        for (int i = 10; i < lineArray.length; i += 3) {
                            String reviewName = lineArray[i];
                            int rating = Integer.parseInt(lineArray[i + 1]);
                            String review = lineArray[i + 2];
                            Review reviewObj = new Review(reviewName, rating, review);
                            media.addReview(reviewObj);
                        }
                    }

                    studio.addRevenue(revenue);
                    studio.addSpendings(cost);
                }
            }
            return true;
        } catch (Exception e) {

            return false;
        }
    }


}
