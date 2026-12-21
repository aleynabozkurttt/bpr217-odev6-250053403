package arayuz;

import javafx.scene.control.*;
import javafx.scene.layout.*;

public class KitapFormu extends GridPane {
    public KitapFormu(ListView<String> liste) {
        TextField ad = new TextField();
        Button ekle = new Button("Kitap Ekle");

        add(ad, 0, 0);
        add(ekle, 1, 0);

        ekle.setOnAction(e -> {
            if (!ad.getText().isBlank()) {
                liste.getItems().add(ad.getText());
                ad.clear();
            }
        });
    }
}
