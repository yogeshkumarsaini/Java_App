module javaapp {

    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;

    opens com.internshala.javafx to javafx.fxml;
    exports com.internshala.javafx;
}
