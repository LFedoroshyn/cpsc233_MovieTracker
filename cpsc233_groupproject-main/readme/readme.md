# Author:
Logan Fedoroshyn, Navanit Acharya, Rishav Gautam

# Class information:
### Core Classes

- **Main**: Entry point for the console version(Run on terminal). Manages global state with `ArrayList` collections for media, studios, and directors. Loads data at startup.
- **MainApplication**: JavaFX entry point. Sets up the GUI stage and loads the FXML file.
- **MainController**: Handles all JavaFX UI interactions:
    - Adding/updating movies and TV shows
    - Managing studios and directors
    - Loading and saving data
    - Displaying complex data of media

---

### Media Hierarchy

- **Media (abstract)**: Base class for all media types. Includes common fields like title, genre, cost, revenue, and reviews.
- **Movie**: Extends `Media`. Adds `runtime` (minutes) and `timeInTheatres` (weeks).
- **Television**: Extends `Media`. Adds `numberOfEpisodes` and `numberOfSeasons`.

---

### Data Management

- **LoadData**: Reads media data from files.
- **SaveData**: Saves media, studio, and director data in a file.
- **DataInputFunctions**: Console-only helper for validating and processing user input.
- **OutputFunctions**: Provides reports such as:
    - Top 10 highest-grossing movies
    - Studio and director performance
    - Genre analysis

---

### Menu


-  Handles console-based user interaction and navigation. Includes:
- Options for adding studios, directors, movies, and TV shows
- Tools to update media with reviews, revenue, and episode/theatre data
- Output options for viewing media, director, studio, and review data
- Analytics options (e.g., top directors, successful studios, genre insights)
- System controls like loading, saving, and quitting the program

---

### Core Attribute Classes

- **Studio**: Tracks studios and financials like `totalRevenue` and `totalSpendings`.
- **Director**: Manages directors and their associated media.
- **Genre (enum)**: Defines genres like `ACTION`, `COMEDY`, etc.
- **Review**: Stores user ratings (1–10) and comments.

---

# Program description: Media Tracker Program
**MediaTracker** is a Java-based application that can manage and analyze data related to all media including: movies and television shows. 
- It has a **console interface** that can be run on the terminal and an interactive **Graphical User Interface**.

### Key Features

- **Media Management**: Create and update movies and TV shows, link them to studios and directors, and track relevant attributes (e.g., revenue, reviews, runtime).
- **Load and save data features**
- **Analytics & Reporting**: Generate insights such as top-grossing films, most acclaimed projects, best genres, and performance metrics for studios and directors.
- **User Interaction**:
  - **Console**: `Menu` class provides structured text-based navigation.
  - **GUI**: JavaFX interface managed by `MainController` enables intuitive data entry and visualization.

### Structure Overview

- **Class Design**: Object-oriented architecture with abstract base class `Media`, and subclasses `Movie` and `Television`.
- **Data Handling**: `LoadData` and `SaveData` manage data.
- **Supporting Classes**: `Studio`, `Director`, `Review`, and `Genre` add attributes to the media.

# How to run program
java --module-path --add-modules
javafx.controls,javafx.fxml -jar mediaTracker.jar

