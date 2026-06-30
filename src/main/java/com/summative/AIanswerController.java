package com.summative;


import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class AIanswerController {
    @FXML
    private WebView answer;

    @FXML
    private ImageView close_button;

    @FXML
    private AnchorPane rootPane;




    private double deltaX;
    private double deltaY;

    @FXML
    public void initialize() {
        answer.setPageFill(Color.TRANSPARENT);
        rootPane_setupDrag(); 
        // scrollPane_setupDrag();
    }


    public void close() {
        Stage stage = (Stage) close_button.getScene().getWindow();
        stage.close();
    }

    private void rootPane_setupDrag() {
        rootPane.setOnMousePressed(e -> {
            deltaX = e.getSceneX();
            deltaY = e.getSceneY();
        });
        rootPane.setOnMouseDragged(e -> {
            Stage stage = (Stage) rootPane.getScene().getWindow();
            stage.setX(e.getScreenX() - deltaX);
            stage.setY(e.getScreenY() - deltaY);
        });
    }

    // private void scrollPane_setupDrag() {
    //     scrollPane.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_PRESSED, e -> {
    //         deltaX = e.getSceneX();
    //         deltaY = e.getSceneY();
    //     });
    //     scrollPane.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_DRAGGED, e -> {
    //         Stage stage = (Stage) scrollPane.getScene().getWindow();
    //         stage.setX(e.getScreenX() - deltaX);
    //         stage.setY(e.getScreenY() - deltaY);
    //     });
    // }

    public void setAnswer(String text){
        answer.getEngine().loadContent(text);
    }
}
