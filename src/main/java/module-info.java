module org.example.tamagotchiopgave {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.tamagotchiopgave to javafx.fxml;
    exports org.example.tamagotchiopgave;

}