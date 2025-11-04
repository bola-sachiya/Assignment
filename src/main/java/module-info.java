module lk.ijse.client_chat_room {
    requires javafx.controls;
    requires javafx.fxml;


    opens lk.ijse.client_chat_room to javafx.fxml;
    exports lk.ijse.client_chat_room;
}