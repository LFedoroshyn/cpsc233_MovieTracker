package MediaTracker;


import MediaTracker.media.Media;
import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Studio;
import java.util.*;

//Imports above

/**
 * CPSC 233 W25 Group Project
 *
 * Main shell stores the main information and data for the media tracker
 *
 * @author Rishav Gautam, Navanit Acharya, Logan Fedoroshyn
 * @email rishav.gautam@ucalgary.ca, navanit.acharya@ucalgary.ca, logan.fedoroshyn@ucalgary.ca
 */
public final class MainShell {

    private static Media selectedMedia;

    private static Studio selectedStudio;

    private static Director selectedDirector;



    public static Media getSelectedMedia() {

        return selectedMedia;

    }


    public static void setSelectedMedia(Media media) {

        selectedMedia = media;

    }



    public static Studio getSelectedStudio() {

        return selectedStudio;

    }



    public static void setSelectedStudio(Studio studio) {

        selectedStudio = studio;

    }



    public static Director getSelectedDirector() {

        return selectedDirector;

    }



    public static void setSelectedDirector(Director director) {

        selectedDirector = director;

    }

    /**
     * arrayList of all studios tracked
     */
    private static ArrayList<Studio> allStudios = new ArrayList<>();
    /**
     * arrayList of all directors being tracked
     */
    private static ArrayList<Director> allDirectors = new ArrayList<>();
    /**
     * arrayList of all medias being tracked
     */
    private static ArrayList<Media> allMedias = new ArrayList<>();

    /**
     * gets arrayList of all medias being tracked
     * @return arraylist containing every media sorted alphabetically
     */
    public static ArrayList<Media> getAllMedias(){
        Collections.sort(allMedias);
        return allMedias;
    }

    /**
     * gets arrayList of all studios being tracked
     * @return arraylist containing every studio sorted alphabetically
     */
    public static ArrayList<Studio> getAllStudios(){
        Collections.sort(allStudios);
        return allStudios;
    }

    /**
     * gets arrayList of all directors being tracked
     * @return arraylist containing every director sorted alphabetically
     */
    public static ArrayList<Director> getAllDirectors(){
        Collections.sort(allDirectors);
        return allDirectors;
    }

    /**
     * adds director to the arrayList
     * @param newDirector director being added
     */
    public static void addDirector(Director newDirector) {
        MainShell.allDirectors.add(newDirector);
    }

    /**
     * adds a studio to the arrayList
     * @param newStudio studio being added
     */
    public static void addStudio(Studio newStudio) {
        MainShell.allStudios.add(newStudio);
    }

    /**
     * adds a media to the arrayList
     * @param newMedia media being added
     */
    public static void addMedia(Media newMedia) {
        MainShell.allMedias.add(newMedia);
    }

}




