module MediaTracker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens MediaTracker to javafx.fxml;
    exports MediaTracker;
}