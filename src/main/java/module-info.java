module com.example.bloco {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.bloco to javafx.fxml;
    exports com.example.bloco;
}