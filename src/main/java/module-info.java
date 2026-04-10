module com.example.week11_lab2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.week11_lab2 to javafx.fxml;
    exports com.example.week11_lab2;
}