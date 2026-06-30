package com.summative;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class petStage extends Stage{
    public petStage(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("pet.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);


            this.initStyle(StageStyle.TRANSPARENT); //make the title bar disappear
            scene.setFill(Color.TRANSPARENT);
            this.setAlwaysOnTop(true);
            this.setResizable(false);



            
            this.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
