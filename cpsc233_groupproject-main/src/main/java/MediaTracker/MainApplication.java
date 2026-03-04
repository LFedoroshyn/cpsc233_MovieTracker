package MediaTracker;

import MediaTracker.fileHandling.LoadData;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;


/**
 * CPSC 233 W25 Group Project
 *
 * main class that starts running the application and GUI
 *
 * @author Rishav Gautam, Navanit Acharya, Logan Fedoroshyn
 * @email rishav.gautam@ucalgary.ca, navanit.acharya@ucalgary.ca, logan.fedoroshyn@ucalgary.ca
 */
public class MainApplication extends Application {

    /**
     *
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     * @throws IOException
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("Main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        stage.setTitle("Movie and Media Tracker");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * launches program from main
     * @param args arguments loaded
     */
    public static void main(String[] args) {
        boolean isFileToLoad = checkLoadedFile(args);

        if (isFileToLoad) {
            File mediaDataFile = new File(args[0]);
            verifyFile(mediaDataFile);
            LoadData.load(mediaDataFile);

        }
        launch();
    }

    /**
     * tests the provided file name to see if it exists
     * @param mediaDataFile the given file
     */
    private static void  verifyFile(File mediaDataFile) {
        if (!mediaDataFile.exists()) {
            System.err.println("The media data file does not exist!");
            System.exit(1);
        } else {

        }
    }

    /**
     * checks there is only one arg if trying to load a file as an arg
     * @param args the file included as an arg (should be a csv txt file)
     * @return true iff there is a single file to check
     */
    private static boolean checkLoadedFile(String[] args) {
        if (args.length == 0) {
            return false;
        } else if (args.length == 1) {
            return true;
        } else {
            System.err.println("Tracker requires 1 save file argument");
            System.exit(1);
            return false;
        }
    }
}