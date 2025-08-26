package com.yoselinsystems.imagenes.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ImagenesController {
    @FXML
    private Button btnMostrar;

    @FXML
    void onDraw(ActionEvent event) throws FileNotFoundException {
        try{
        FileInputStream fis = new FileInputStream("C:\\Users\\yosel\\Downloads\\koala.png");
        Image imagen = new Image(fis, 250, 300, false, false);

        //Setting the image view
        ImageView imagenView = new ImageView(imagen);

        //Setting the position of the image
        imagenView.setX(100);
        imagenView.setY(55);

        //Creating a Group object
        Group root = new Group(imagenView);
        //Creating a scene object
        Scene scene = new Scene(root, 600, 500);

        Stage stage = new Stage();

        stage.setScene(scene);
        stage.show();
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }


    }

}
