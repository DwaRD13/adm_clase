module com.procode.clase {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.procode.clase to javafx.fxml;
    exports com.procode.clase;
}