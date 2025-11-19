package com.moubassher.icons_gallery;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class IconsMain extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        VBox root = FXMLLoader.load(this.getClass().getResource("gallery.fxml"));
        Scene scene = new Scene(root, 400, 500);
        stage.setScene(scene);
        stage.show();
    }
}
