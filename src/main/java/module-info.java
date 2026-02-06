module com.example.apcsfinalproect {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.apcsfinalproect to javafx.fxml;
    exports com.example.apcsfinalproect;
}