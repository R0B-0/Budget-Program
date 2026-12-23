module com.nilsf {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.nilsf to javafx.fxml;
    exports com.nilsf;
}
