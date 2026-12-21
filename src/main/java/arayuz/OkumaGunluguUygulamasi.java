package arayuz;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class OkumaGunluguUygulamasi extends Application {
    public void start(Stage stage) {
        ListView<String> liste = new ListView<>();
        liste.getItems().add("Nutuk");

        BorderPane panel = new BorderPane();
        panel.setTop(new Label("BPR217 Ödev 6 | Aleyna Bozkurt | 250053403"));
        panel.setCenter(liste);
        panel.setBottom(new KitapFormu(liste));

        stage.setScene(new Scene(panel, 500, 300));
        stage.setTitle("Okuma Günlüğü");
        stage.show();
    }
}
