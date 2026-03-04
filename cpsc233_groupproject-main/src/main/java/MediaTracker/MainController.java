package MediaTracker;

import MediaTracker.fileHandling.LoadData;
import MediaTracker.fileHandling.SaveData;
import MediaTracker.media.Media;
import MediaTracker.media.Movie;
import MediaTracker.media.Television;
import MediaTracker.mediaAttributes.Director;
import MediaTracker.mediaAttributes.Genre;
import MediaTracker.mediaAttributes.Review;
import MediaTracker.mediaAttributes.Studio;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.application.Platform;
import MediaTracker.MainShell;



import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/**
 * CPSC 233 W25 Group Project
 *
 * MainController uses event driven functions to allow user interactions with the GUI
 *
 *
 * @author Logan Fedoroshyn, Rishav Gautam, Navanit Acharya
 * @email logan.fedoroshyn@ucalgary.ca, rishav.gautam@ucalgary.ca, navanit.acharya@ucalgary.ca
 */
public class MainController {
    //JavaFX id's
    @FXML public VBox moviesContainer;

    @FXML public VBox tvShowsContainer;

    @FXML public VBox studiosContainer;

    @FXML public VBox directorContainer;
    public TextField movieTitle;
    public TextField movieCost;
    public ChoiceBox<Genre> movieGenreChoice;
    public ChoiceBox<Director> movieDirectorChoice;
    public ChoiceBox<Studio> movieStudioChoice;
    public TextField movieRevenue;
    public TextField movieTimeInTheatres;
    public TextField movieRuntime;
    public TextField showTitle;
    public TextField showCost;
    public ChoiceBox<Genre> showGenreChoice;
    public ChoiceBox<Director> showDirectorChoice;
    public ChoiceBox<Studio> showStudioChoice;
    public TextField showRevenue;
    public TextField showEpisodes;
    public TextField showSeasons;
    public TextField studioName;
    public TextField directorName;
    public TextField reviewName;
    public Slider reviewRating;
    public TextArea reviewReview;
    public ChoiceBox<Media> mediaChoice;
    public ChoiceBox<Movie> movieChoice;
    public TextField updateMovieRevenue;
    public TextField updateTimeInTheatres;
    public TextField updateShowRevenue;
    public TextField updateEpisodes;
    public TextField updateSeasons;
    public Label leftStatus;
    public TextArea showDescription;
    public TextArea movieDescription;
    public ChoiceBox<Television> showChoice;
    public TextArea outputTextArea;



    @FXML
    private Font x1;

    @FXML
    private Color x2;

    @FXML
    private Font x3;

    @FXML
    private Color x4;

    /**
     * initializes the gui with starting values for choiceboxes
     */
    @FXML
    public void initialize(){
        movieGenreChoice.getItems().addAll(Genre.values());
        showGenreChoice.getItems().addAll(Genre.values());
        updateChoiceBoxes();

        //load initial data

        Platform.runLater(() -> {

            refreshAllDisplays();

        });


    }


    /**
     * helper function to update the choiceboxes when data is changed
     */
    private void updateChoiceBoxes(){

        //clears old data before updating the choiceboxes
        movieChoice.getItems().clear();
        showChoice.getItems().clear();
        mediaChoice.getItems().clear();
        movieDirectorChoice.getItems().clear();
        showDirectorChoice.getItems().clear();
        movieStudioChoice.getItems().clear();
        showStudioChoice.getItems().clear();

        for (Media media : MainShell.getAllMedias()){
            if(media instanceof Movie movie){
                movieChoice.getItems().add(movie);
            } else if (media instanceof Television show){
                showChoice.getItems().add(show);
            }
            mediaChoice.getItems().add(media);

        }

        for (Director director : MainShell.getAllDirectors()){
            showDirectorChoice.getItems().add(director);
            movieDirectorChoice.getItems().add(director);
        }

        for (Studio studio : MainShell.getAllStudios()){
            showStudioChoice.getItems().add(studio);
            movieStudioChoice.getItems().add(studio);

        }
    }


    /**
     * creates a new movie object based on the textfields and choiceboxes
     */
    @FXML
    public void addMovie(){
        //gets and verifys data first
        String title = movieTitle.getText();
        if (title.isEmpty()){ //if statements ensure valid input
            leftStatusMessage("Movie Needs a name to add");
            return;
        }
        Double cost = getTextFieldPositiveDouble(movieCost);
        if (cost == null){
            leftStatusMessage("Movie Cost needs to be a positive integer");
            return;
        }
        Double revenue = getTextFieldPositiveDouble(movieRevenue);
        if (revenue == null){
            leftStatusMessage("Movie Revenue needs to be a positive integer");
            return;
        }
        Director director = (Director)movieDirectorChoice.getValue();
        if (director == null){
            leftStatusMessage("Select a Director, or add a director to select");
            return;
        }
        Studio studio = (Studio)movieStudioChoice.getValue();
        if (studio == null){
            leftStatusMessage("Select a Studio, or add a studio to select");
            return;
        }
        Genre genre = (Genre)movieGenreChoice.getValue();
        if (genre == null){
            leftStatusMessage("Select a Genre");
            return;
        }
        Integer timeInTheatres = getTextFieldPositiveInt(movieTimeInTheatres);
        if (timeInTheatres == null){
            leftStatusMessage("Time in Theatres needs to be a positive integer or 0");
            return;
        }
        Integer runtime = getTextFieldPositiveInt(movieRuntime);
        if (runtime == null){
            leftStatusMessage("movie Runtime needs to be a positive integer");
            return;
        }
        String description = movieDescription.getText();

        //then creates the movie based on the data

        boolean preExisting = false;
        Movie movie = new Movie(title,studio,director,genre,cost,revenue,description,runtime,timeInTheatres);
        for(Media media : MainShell.getAllMedias()){
            if (media instanceof Movie otherMovie){ //checks for preexisting movie using equals
                if(movie.equals(otherMovie)){
                    preExisting = true;
                    leftStatusMessage("Movie already exists");
                } else if (movie.getTitle().equals(otherMovie.getTitle())){
                    preExisting = true;
                    leftStatusMessage("Movie with that name exists already, try adding a date to the name");
                }
            }
        }
        if (!preExisting) { //adds movie
            MainShell.addMedia(movie);
            studio.addSpendings(cost);
            studio.addRevenue(revenue);
            updateChoiceBoxes();

            leftStatusMessage("Movie was added successfully");
        }

        refreshAllDisplays();

    }

    /**
     * creates a new tv show based on textfields and choiceboxes
     */
    @FXML
    public void addShow(){
        //gets show data
        String title = showTitle.getText();
        if (title.isEmpty()){
            leftStatusMessage("Show needs a name to add");
            return;
        }
        Double cost = getTextFieldPositiveDouble(showCost);
        if (cost == null){
            leftStatusMessage("Show Cost needs to be a positive integer");
            return;
        }
        Double revenue = getTextFieldPositiveDouble(showRevenue);
        if (revenue == null){
            leftStatusMessage("Show Revenue needs to be a positive integer");
            return;
        }
        Director director = (Director)showDirectorChoice.getValue();
        if (director == null){
            leftStatusMessage("Select a Director, or add a director to select");
            return;
        }
        Studio studio = (Studio)showStudioChoice.getValue();
        if (studio == null){
            leftStatusMessage("Select a Studio, or add a studio to select");
            return;
        }
        Genre genre = (Genre)showGenreChoice.getValue();
        if (genre == null){
            leftStatusMessage("Select a Genre");
            return;
        }
        Integer episodes = getTextFieldPositiveInt(showEpisodes);
        if (episodes == null){
            leftStatusMessage("Number of episodes needs to be a positive integer");
            return;
        }
        Integer seasons = getTextFieldPositiveInt(showSeasons);
        if (seasons == null){
            leftStatusMessage("number of seasons needs to be a positive integer");
            return;
        }
        String description = showDescription.getText();

        //creates show object using data
        boolean preExisting = false;
        Television television = new Television(title,studio,director,genre,cost,revenue,description,episodes,seasons);
        for(Media media : MainShell.getAllMedias()){
            if (media instanceof Television otherShow){ //checks if show already exists
                if(television.equals(otherShow)){
                    preExisting = true;
                    leftStatusMessage("TV show already exists");
                } else if (television.getTitle().equals(otherShow.getTitle())){
                    preExisting = true;
                    leftStatusMessage("TV show with that name exists already, try adding a date to the name");
                }
            }
        }
        if (!preExisting) { //adds the show to tracker
            MainShell.addMedia(television);
            studio.addSpendings(cost);
            studio.addRevenue(revenue);
            updateChoiceBoxes();

            leftStatusMessage("TV show was added successfully");

            refreshAllDisplays();
        }
    }

    /**
     * creates a new studio based on textfield
     */
    @FXML
    public void addStudio(){
        String name = studioName.getText();
        if (!name.isEmpty()) {
            Studio studio = new Studio(name); //creates studio
            for (Studio otherStudio : MainShell.getAllStudios()){ //checks if studio of name exists already
                if(studio.equals(otherStudio)){
                    leftStatusMessage("Studio " + studio.getName() +" already exists");
                    return;
                }
            }
            MainShell.addStudio(studio); //adds new studio if unique
            updateChoiceBoxes();

            leftStatusMessage("Studio "+ name +" was added");
        } else {
            leftStatusMessage("Studio needs a name to be added");
        }
        refreshAllDisplays();

    }

    /**
     * creates a new director based on textfield
     */
    @FXML
    public void addDirector(){
        String name = directorName.getText();
        if (!name.isEmpty()) {
            Director director = new Director(name); //creates director
            for (Director otherDirector : MainShell.getAllDirectors()){
                if(director.equals(otherDirector)){ //checks if director of name exists already
                    leftStatusMessage("Director " + director.getName() +" already exists");
                    return;
                }
            }
            MainShell.addDirector(director); //adds new director is unique
            updateChoiceBoxes();
            leftStatusMessage("Director "+ name +" was added");
        } else {
            leftStatusMessage("Director needs a name to be added");
        }
        refreshAllDisplays();

    }

    /**
     * adds a new review to some media based on textfields and a slider
     */
    @FXML
    public void addReview(){
        Media media = (Media)mediaChoice.getValue(); //gets media review is linked to
        if (media == null){
            leftStatusMessage("Select a movie or TV show to review");
            return;
        }
        String reviewer = reviewName.getText(); //gets reviewers name
        if (reviewer.isEmpty()){
            leftStatusMessage("Enter the name of the reviewer");
            return;
        }
        int rating = (int)reviewRating.getValue(); //gets int rating
        String reviewText = reviewReview.getText();
        if (reviewText.isEmpty()){
            leftStatusMessage("Enter a review"); //gets review
            return;
        }
        Review review = new Review(reviewer,rating,reviewText); //creates review and adds to media
        media.addReview(review);
        refreshAllDisplays();


    }

    /**
     * updates movie data that changes over time
     */
    @FXML void updateMovie(){
        Movie movie = (Movie)movieChoice.getValue();
        if (movie == null){
            leftStatusMessage("Select a movie to edit");
            return;
        }
        Integer timeInTheatres = getTextFieldPositiveInt(updateTimeInTheatres);
        if(!(timeInTheatres == null)){
            movie.setTimeInTheatres(timeInTheatres);
            leftStatusMessage("Time in theatres was updated");
        }
        Double revenue = getTextFieldPositiveDouble(updateMovieRevenue);
        if(!(revenue == null)){
            movie.addRevenue(revenue);
            if(!(timeInTheatres == null)){
                leftStatusMessage("Time in theatres and Revenue was updated");
            }
            leftStatusMessage("Revenue was updated");
        }

        if (revenue == null && timeInTheatres == null){
            leftStatusMessage("Change a textfield to update the movie");
        }
        refreshAllDisplays();

    }

    /**
     * updates show data that changes over time
     */
    @FXML void updateShow(){
        Television television = (Television) showChoice.getValue();
        if (television == null){
            leftStatusMessage("Select a show to edit");
            return;
        }
        Integer episodes = getTextFieldPositiveInt(updateEpisodes);
        if(!(episodes == null)){
            television.setNumberOfEpisodes(episodes);
            leftStatusMessage("number of episodes was updated");
        }
        Integer seasons = getTextFieldPositiveInt(updateSeasons);
        if(!(seasons == null)){
            television.setNumberOfSeasons(seasons);
            if(!(episodes == null)) {
                leftStatusMessage("number of episodes and seasons were updated");
            }
            leftStatusMessage("number of seasons was updated");
        }
        Double revenue = getTextFieldPositiveDouble(updateShowRevenue);
        if(!(revenue == null)){
            television.addRevenue(revenue);
            if(!(episodes == null)) {
                if(!(seasons == null)) {
                    leftStatusMessage("number of episodes and seasons and revenue were updated");
                }
                leftStatusMessage("number of episodes and revenue were updated");
            }
            if(!(seasons == null)) {
                leftStatusMessage("number of seasons and revenue were updated");
            }
            leftStatusMessage("revenue was updated");
        }
        if(seasons==null && episodes == null && revenue == null){
            leftStatusMessage("Change a textfield to update the show");
        }
        refreshAllDisplays();


    }

    /**
     * loads all data from a csv file
     */
    @FXML
    public void load(){
        final FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File("."));
        File loadFile = fileChooser.showOpenDialog(new Stage());

        //loads the file to internal storage

        if(LoadData.load(loadFile)){ //upon successful load, the gui is updated based on new internal data
            updateChoiceBoxes();
            leftStatusMessage("Media Data was loaded Successfully");
        } else {
            leftStatusMessage("Media Data failed to load");
        }
        refreshAllDisplays();
    }

    /**
     * saves all data to a csv file names MediaData.txt
     */
    @FXML
    public void save(){
        try{
            File saveFile = new File("MediaData.txt");
            saveFile.createNewFile(); //creates basic save file if it does not exist
            if (SaveData.Save(saveFile)){
                leftStatusMessage("data saved to " +saveFile.getName()+" successfully");
            } else {
                leftStatusMessage("data save failed");
            }

        } catch (Exception e) {
            leftStatusMessage("data save failed");
        }
        refreshAllDisplays();
    }

    /**
     * saves data to a csv file of users choice
     */
    @FXML
    public void saveAs(){
        final FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File(".")); //lets user choose save file
        File saveFile = fileChooser.showOpenDialog(new Stage());
        if(SaveData.Save(saveFile)){
            leftStatusMessage("data saved to " +saveFile.getName()+" successfully");
        } else {
            leftStatusMessage("data save failed");
        }
        refreshAllDisplays();

    }

    /**
     * ends program
     */
    @FXML
    public void quit(){
        System.exit(0);
    }

    /**
     * checks if a textField has a positive integer
     * @param input textfield being tested
     * @return integer value in the textfield or null if the textfield contains something else
     */
    private Integer getTextFieldPositiveInt(TextField input){
        int intInput;
        try {
            intInput = Integer.parseInt(input.getText());
            if (intInput>=0) {
                return intInput;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }

    }

    /**
     * checks if a textField has a positive double
     * @param input textfield being tested
     * @return double value in the textfield or null if the textfield contains something else
     */
    private Double getTextFieldPositiveDouble(TextField input){
        double doubleInput;
        try {
            doubleInput = Double.parseDouble(input.getText());
            if (doubleInput>=0) {
                return doubleInput;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * shows program info in alert box
     */
    @FXML
    private void about(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION,"Media Information Tracker" +
                "\nProcesses, displays and stores data related to Movies and Shows" +
                "\nAuthors: Logan Fedoroshyn, Rishav Gautam, Navanit Acharya" +
                "\nEmail's: logan.fedoroshyn@ucalgary.ca, rishav.gautam@ucalgary.ca, navanit.acharya@ucalgary.ca" +
                "\nVersion: v3.0" +
                "\nExtra Instruction is available in README");
        alert.show();
    }



    /**
     * updates the status message in the lefthand menu
     * @param message message to update too
     */
    private void leftStatusMessage(String message){
        leftStatus.setText(message);
    }
    /**
     * handles action to display top ten grossing movies.
     * retrieves the formatted result from OutputFunctions and displays it to outputTextArea.
     */
    @FXML
    private void handleTopTenGrossing() {
        // get the list of top 10 grossing movies as a formatted string

        List<Movie> movies = new ArrayList<>();

        for (Media media : MainShell.getAllMedias()) { // Collect all movies
            if (media instanceof Movie) {
                movies.add((Movie) media);
            }
        }

        movies.sort((m1, m2) -> Double.compare(m2.getRevenue(), m1.getRevenue())); // Sort movies by revenue

        if (movies.isEmpty()) {
            outputTextArea.setText("No movies found.");
            return;
        }

        StringBuilder result = new StringBuilder("Top 10 Highest-Grossing Movies:\n");
        for (int i = 0; i < Math.min(10, movies.size()); i++) {
            result.append(i + 1)
                    .append(". ")
                    .append(movies.get(i).getTitle())
                    .append(" - Revenue: $")
                    .append(movies.get(i).getRevenue())
                    .append("\n");
        }

        outputTextArea.setText(result.toString());
    }
    /**
     * Prints the most successful studio by total revenue.
     */
    public void printMostSuccessfulStudio() {
        Studio bestStudio = null;
        double maxRevenue = 0;

        for (Studio studio : MainShell.getAllStudios()) { // Loop through all studios
            double studioRevenue = studio.getTotalRevenue(); // Get total revenue of this studio
            if (studioRevenue > maxRevenue) { // Compare with current highest revenue
                maxRevenue = studioRevenue;
                bestStudio = studio;
            }
        }

        if (bestStudio != null) {
            outputTextArea.setText("Most Successful Studio: " + bestStudio.getName() + "\n Total Revenue: $" + maxRevenue + "\nNet Profit: $" + bestStudio.getNetProfit());
        } else {
            outputTextArea.setText("No studios found.");
        }
    }

    /**

     Prints the director with the most projects.*/
    public void printDirectorWithMostProjects() {
        Director mostProjectsDirector = null;
        int maxProjects = 0;

        for (Director director : MainShell.getAllDirectors()) { // Iterate through all directors
            int projectCount = director.getMedias().size(); // Count projects made by this director
            if (projectCount > maxProjects) { // Check if this director has more projects than the current max
                maxProjects = projectCount;
                mostProjectsDirector = director;
            }
        }

        if (mostProjectsDirector != null) {
            outputTextArea.setText("Director with Most Projects: " + mostProjectsDirector.getName() + "\nTotal Projects: " + maxProjects);
        } else {
            outputTextArea.setText("No directors found.");
        }
    }

    /**
     * Prints the most critically acclaimed project (highest average rating).
     */
    public void printCriticallyAcclaimed() {
        Media bestRatedMedia = null;
        double highestRating = 0;

        for (Media media : MainShell.getAllMedias()) { // Iterate through all media
            double currentRating = media.getAverageRating();
            if (currentRating > highestRating) { // Check if this media has the highest rating
                highestRating = currentRating;
                bestRatedMedia = media;
            }
        }
        if (bestRatedMedia != null) {
            outputTextArea.setText("Most Critically Acclaimed Project: " + bestRatedMedia.getTitle() + "\nAverage Rating: " + bestRatedMedia.getAverageRating());
        } else {
            outputTextArea.setText("No projects available.");
        }
    }

    /**
     * Prints the longest-running TV show by the number of seasons.
     */
    public void printLongestRunningTVShow() {
        Television longestShow = null;
        int mostSeasons = 0;

        for (Media media : MainShell.getAllMedias()) { // Look for television shows
            if (media instanceof Television) {
                Television show = (Television) media;
                if (show.getNumberOfSeasons() > mostSeasons) { // Check for highest number of seasons
                    mostSeasons = show.getNumberOfSeasons();
                    longestShow = show;
                }
            }
        }

        if (longestShow != null) {
            outputTextArea.setText("Longest Running TV Show: " + longestShow.getTitle() + "\nNumber of Seasons: " + mostSeasons);
        } else {
            outputTextArea.setText("No television shows found.");
        }
    }

    /**
     * calculates and displays genre with highest average rating.
     * only genres with at least one media entry considered.
     * if no genres have rated media, appropriate message is shown.
     */
    public void printBestGenre() {
        // map to store average rating for each genre
        HashMap<Genre, Integer> genreRating = new HashMap<>();

        // loop through all genre types
        for (Genre genre : Genre.values()) {
            int totalRating = 0;
            int numberOfMediaInGenre = 0;

            // loop through all media to find those belonging to current genre
            for (Media media : MainShell.getAllMedias()) {
                if (media.getGenre() == genre) {
                    totalRating += media.getAverageRating();
                    numberOfMediaInGenre++;
                }
            }

            // store average rating if there is at least one media item
            if (numberOfMediaInGenre > 0) {
                genreRating.put(genre, totalRating / numberOfMediaInGenre);
            } else {
                genreRating.put(genre, 0); // no valid media, assign 0
            }
        }

        // identify genre with highest average rating
        int bestGenreRating = 0;
        Genre bestGenre = null;

        for (Genre genre : genreRating.keySet()) {
            if (genreRating.get(genre) > bestGenreRating) {
                bestGenreRating = genreRating.get(genre);
                bestGenre = genre;
            }
        }

        // output the result to UI
        if (bestGenre != null && bestGenreRating > 0) {
            outputTextArea.setText("The Highest Rated Genre is " + bestGenre + " with an average rating of " + bestGenreRating);
        } else {
            outputTextArea.setText("No genres found.");
        }
    }

    /**
     * finds and displays director with highest average project rating.
     * only projects with valid ratings are considered.
     * if no directors have rated projects, appropriate message shown.
     */
    @FXML
    public void printDirectorWithHighestRatedProjects() {
        Director highestRatedDirector = null;
        double highestAverageRating = 0;

        for (Director director : MainShell.getAllDirectors()) { // Loop through all directors
            double totalRating = 0;
            int ratedProjects = 0;

            for (Media media : director.getMedias()) { // Loop through each director's projects
                double rating = media.getAverageRating();
                if (rating > 0) { // Only count projects with valid ratings
                    totalRating += rating;
                    ratedProjects++;
                }
            }

            if (ratedProjects > 0) {
                double averageRating = totalRating / ratedProjects; // Calculate average rating
                if (averageRating > highestAverageRating) { // Update if this director has the highest rating
                    highestAverageRating = averageRating;
                    highestRatedDirector = director;
                }
            }
        }

        if (highestRatedDirector != null) {

            outputTextArea.setText("Director with Highest Rated Projects: " + highestRatedDirector.getName()+"\nAverage Rating: " + highestAverageRating);
        } else {
            outputTextArea.setText("No directors with rated projects found.");
        }
    }


    /**
     * displays average rating for each available studio in system.
     * if studio has no rated projects, it will show corresponding message.
     * results are shown in outputTextArea on UI.
     */
    @FXML
    public void printAverageStudioRatingtxt() {
        // get all studios from MainShell
        List<Studio> studios = MainShell.getAllStudios();

        // check if there are any studios to process
        if (studios == null || studios.isEmpty()) {
            outputTextArea.setText("No studios available.");
            return;
        }

        StringBuilder sb = new StringBuilder();

        // loop through each studio
        for (Studio studio : studios) {
            double totalRating = 0;
            int ratingCount = 0;

            // loop through media projects of studio
            for (Media media : studio.getMedias()) {
                double rating = media.getAverageRating();
                if (rating > 0) {
                    totalRating += rating;
                    ratingCount++;
                }
            }

            // if the studio has rated media, calculate and append average
            if (ratingCount > 0) {
                double averageRating = totalRating / ratingCount;
                sb.append("Studio: ").append(studio.getName())
                        .append(" | Average Rating: ").append(averageRating).append("\n");
            } else {
                // if no ratings available for studio
                sb.append("Studio: ").append(studio.getName())
                        .append(" | No ratings available.\n");
            }
        }

        // display result in output text area
        outputTextArea.setText(sb.toString());
    }


    // Method to refresh all displays

    private void refreshAllDisplays() {

        refreshMoviesDisplay();

        refreshTVShowsDisplay();

        refreshStudiosDisplay();

        refreshDirectorsDisplay();

    }



    /**
     * Refreshes the movie list in the UI by clearing and repopulating the container.
     */
    private void refreshMoviesDisplay() {
        if (moviesContainer == null) return;

        moviesContainer.getChildren().clear();

        for (Media media : MainShell.getAllMedias()) {
            if (media instanceof Movie) {
                Button btn = createMediaButton(media);
                btn.setOnAction(e -> {
                    MainShell.setSelectedMedia(media);
                    highlightSelectedButton(btn, moviesContainer);
                    showMediaDetails(media);
                    leftStatusMessage("Displaying " + media.getTitle() + "'s data");
                });
                moviesContainer.getChildren().add(btn);
            }
        }
    }

    /**
     * Updates the UI to show a list of all TV shows, sorted by title.
     */
    private void refreshTVShowsDisplay() {
        if (tvShowsContainer == null) return;

        tvShowsContainer.getChildren().clear();

        MainShell.getAllMedias().stream()
                .filter(m -> m instanceof Television)
                .sorted(Comparator.comparing(Media::getTitle))
                .forEach(show -> {
                    Button btn = createMediaButton(show);
                    btn.setOnAction(e -> {
                        MainShell.setSelectedMedia(show);
                        highlightSelectedButton(btn, tvShowsContainer);
                        showMediaDetails(show);
                        leftStatusMessage("Displaying " + show.getTitle() + "'s data");
                    });
                    tvShowsContainer.getChildren().add(btn);
                });
    }

    /**
     * Displays all studios in the UI with their respective details on selection.
     */
    private void refreshStudiosDisplay() {
        if (studiosContainer == null) return;

        studiosContainer.getChildren().clear();

        for (Studio s : MainShell.getAllStudios().stream().sorted(Comparator.comparing(Studio::getName)).toList()) {
            Button b = new Button(s.getName());
            b.setMaxWidth(Double.MAX_VALUE);
            b.setStyle("-fx-alignment: CENTER_LEFT; -fx-padding: 5 10;");
            b.setOnAction(e -> {
                MainShell.setSelectedStudio(s);
                highlightSelectedButton(b, studiosContainer);
                showStudioDetails(s);
                leftStatusMessage("Displaying " + s.getName() + "'s data");
            });
            studiosContainer.getChildren().add(b);
        }
    }

    /**
     * Refreshes the director list and shows details when clicked
     */
    private void refreshDirectorsDisplay() {
        if (directorContainer == null) return;

        directorContainer.getChildren().clear();

        List<Director> directors = MainShell.getAllDirectors();
        directors.sort(Comparator.comparing(Director::getName));

        for (Director d : directors) {
            Button b = new Button(d.getName());
            b.setMaxWidth(Double.MAX_VALUE);
            b.setStyle("-fx-alignment: CENTER_LEFT; -fx-padding: 5 10;");
            b.setOnAction(e -> {
                MainShell.setSelectedDirector(d);
                highlightSelectedButton(b, directorContainer);
                showDirectorDetails(d);
                leftStatusMessage("Displaying " + d.getName() + "'s data");
            });
            directorContainer.getChildren().add(b);
        }
    }

    /**
     * Creates a button for the media
     *
     * @param media The media object (Movie or Television)
     * @return A styled Button ready for display
     */
    private Button createMediaButton(Media media) {
        String text = media.getTitle();
        if (media instanceof Television tv) {
            text += " (S" + tv.getNumberOfSeasons() + ")";
        }

        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setStyle("-fx-alignment: CENTER_LEFT; -fx-padding: 5 10;");
        return b;
    }

    /**
     * Highlights when clicking a button
     *
     * @param btn       The button that was clicked
     * @param container The VBox containing all the buttons
     */
    private void highlightSelectedButton(Button btn, VBox container) {
        for (var node : container.getChildren()) {
            if (node instanceof Button) {
                node.setStyle("-fx-alignment: CENTER_LEFT; -fx-padding: 5 10;");
            }
        }
        btn.setStyle("-fx-background-color: #d0d0ff; -fx-alignment: CENTER_LEFT; -fx-padding: 5 10;");
    }

    /**
     * Displays the full details of the selected media in the output area.
     *
     * @param media The media object to display
     */
    private void showMediaDetails(Media media) {
        outputTextArea.setText(media.toLongString());
    }

    /**
     * Displays studio information
     *
     * @param s The studio to display
     */
    private void showStudioDetails(Studio s) {
        StringBuilder sb = new StringBuilder();
        sb.append("Studio: ").append(s.getName()).append("\n");
        sb.append("Total Revenue: $").append(s.getTotalRevenue()).append("\n");
        sb.append("Total Spendings: $").append(s.getTotalSpendings()).append("\n");
        sb.append("Net Profit: $").append(s.getNetProfit()).append("\n\n");

        sb.append("Projects:\n");
        for (Media m : s.getMedias()) {
            sb.append("• ").append(m.getTitle()).append("\n");
        }

        outputTextArea.setText(sb.toString());
    }

    /**
     * Shows information about the selected director and their projects.
     *
     * @param d The director to display
     */
    private void showDirectorDetails(Director d) {
        StringBuilder sb = new StringBuilder();
        sb.append("Director: ").append(d.getName()).append("\n\n");
        sb.append("Projects:\n");
        for (Media m : d.getMedias()) {
            sb.append("• ").append(m.getTitle()).append("\n");
        }

        outputTextArea.setText(sb.toString());
    }


}

