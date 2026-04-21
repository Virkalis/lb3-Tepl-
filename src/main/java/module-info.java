module com.example.teplitsa {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.teplitsa to javafx.fxml;
    exports com.example.teplitsa;
}