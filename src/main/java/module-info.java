module com.tugas.polimorfisme {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.tugas.polimorfisme to javafx.fxml;
    exports com.tugas.polimorfisme;
}