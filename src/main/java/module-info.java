module com.registro.registrojavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.registro.registrojavafx to javafx.fxml;
    exports com.registro.registrojavafx;
}