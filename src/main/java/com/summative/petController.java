package com.summative;

import java.util.Optional;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Slider;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class petController {
    @FXML
    private AnchorPane rootPane;

    @FXML
    private Label weather;

    @FXML
    private ImageView pet;

    @FXML
    private Label temperature;

    @FXML
    private Label loc;

    private weatherData wData = weatherService.getGeneralWeatherData();


    private final weatherForecastStage wStage = new weatherForecastStage();
    private final AIanswerStage aiStage = new AIanswerStage();

    private static MediaPlayer mediaPlayer;

    private double deltaX;
    private double deltaY;
    private double iniX;
    private double iniY;

    public void initialize(){
        setupMouseInteractions();
        refreshPet();
        setupContextMenu();
        setupScrollZoom();
    }

    public void refreshPet(){
        weatherService.refreshWeather();
        wData = weatherService.getGeneralWeatherData();
        weatherInfo currentWeatherInfo = wData.getCurrent();
        
        temperature.setText(currentWeatherInfo.getMaxTemperature() + "°C");

        int weatherCode = currentWeatherInfo.getWeather();
        String weatherType = tool.determineWeather(weatherCode);
        String imagePath = getClass().getResource("/com/summative/" + weatherType +".gif").toExternalForm();
        weather.setText(weatherType);
        Image newImage = new Image(imagePath);
        pet.setImage(newImage);

        final String audio_name = switch (weatherType) {
            case "sunny", "cloudy" -> "sunny_cloudy_sound";
            case "snowy" -> "snowy_sound";
            case "rainy" -> "rainy_sound";
            default -> throw new AssertionError();
        };

        javafx.application.Platform.runLater(() -> {
            if (petController.mediaPlayer != null) {
                petController.mediaPlayer.setVolume(0.0);
                petController.mediaPlayer.stop();
                petController.mediaPlayer.dispose();
                petController.mediaPlayer = null; 
            }

            try {
                String audioPath = getClass().getResource("/com/summative/" + audio_name + ".mp3").toExternalForm();
                Media media = new Media(audioPath);
                
                petController.mediaPlayer = new MediaPlayer(media);
                petController.mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                petController.mediaPlayer.setVolume(0.4);
                petController.mediaPlayer.play();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void setupContextMenu() {
        ContextMenu contextMenu = new ContextMenu();

        MenuItem refreshItem = new MenuItem("Refresh");
        MenuItem adjustVolume = new MenuItem("Adjust volume");
        MenuItem changeLocationItem = new MenuItem("Change location");
        MenuItem closeItem = new MenuItem("Exit the program");
        MenuItem askAI = new MenuItem("Ask AI");
        MenuItem setApiKeyItem = new MenuItem("Set Groq API key");

        
        //----refresh----------
        refreshItem.setOnAction(e -> {
            refreshPet();
            wStage.refreshUI();
        });

        //----adjust volume-----------
        adjustVolume.setOnAction(e -> {
            Dialog<Void> dialog = new Dialog<Void>();
            dialog.setTitle("Adjust volume");
            dialog.setHeaderText("Drag the slider");

            //---make the dialog window always on top-----------
            javafx.stage.Window ownerWindow = rootPane.getScene().getWindow();
            dialog.initOwner(ownerWindow);

            double currentVol = (mediaPlayer != null) ? mediaPlayer.getVolume() : 0.4;
            Slider popupSlider = new Slider(0.0, 1.0, currentVol);
            popupSlider.setShowTickLabels(true);
            popupSlider.setShowTickMarks(true);

            popupSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
                if (mediaPlayer != null) {
                    mediaPlayer.setVolume(newValue.doubleValue());
                }
            });

            VBox box = new VBox(10, popupSlider);
            box.setStyle("-padding: 10px;");
            dialog.getDialogPane().setContent(box);

            dialog.getDialogPane().getButtonTypes().add(ButtonType.OK);

            dialog.showAndWait();


        });

        //------change location----------
        changeLocationItem.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Change Location");
            dialog.setHeaderText("Enter a new city name:");
            dialog.setContentText("City:");

            //---make the dialog window always on top-------------
            javafx.stage.Window ownerWindow = rootPane.getScene().getWindow();
            dialog.initOwner(ownerWindow);

            Optional<String> result = dialog.showAndWait();
            if (result.isPresent()){
                String newCity = result.get();
                if (!newCity.trim().isEmpty()) {
                    weatherService.setLocation(newCity);
                    loc.setText(newCity);
                    refreshPet();
                    wStage.refreshUI();
                    System.out.println("the new city is " + newCity);
                }
            }
        });


        // ------exit the program--------
        closeItem.setOnAction(e -> {
            Platform.exit();
            System.exit(0);
        });

        //----------ask ai-----------
        askAI.setOnAction(e ->{


            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Ask AI");
            dialog.setHeaderText("Enter your question:");
            // dialog.setContentText("City:");

            //---make the dialog window always on top
            javafx.stage.Window ownerWindow = rootPane.getScene().getWindow();
            dialog.initOwner(ownerWindow);

            Optional<String> result = dialog.showAndWait();
            if (result.isPresent()){
                String question = result.get();
                String answer = AiService.getAiReading(question, wData);
                aiStage.setAnswer("<html><body style='width: 355px; background: transparent; " +
                            "font-family: \"Ink Free\", sans-serif; " +
                            "font-size: 22px; " + 
                            "line-height: 1.6; " + 
                            "word-wrap: break-word;'>\n" +
                            "<b>Question: </b>" + question + "<br><br>" +
                            "<b>AI answer: </b><br>" + answer + 
                            "</body></html>");
                if (!aiStage.isShowing()) {
                    aiStage.show();
                }
            }


        });

        //----------set groq api key-----------
        setApiKeyItem.setOnAction(e -> {
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Set Groq API key");
            dialog.setHeaderText("Paste your Groq API key (starts with gsk_).\nGet one for free at console.groq.com/keys");

            //---make the dialog window always on top-------------
            javafx.stage.Window ownerWindow = rootPane.getScene().getWindow();
            dialog.initOwner(ownerWindow);

            //---PasswordField hides the key while typing---
            PasswordField keyField = new PasswordField();
            keyField.setPromptText("gsk_...");
            keyField.setPrefWidth(320);
            keyField.setText(AiService.getApiKey());

            Label status = new Label(AiService.hasApiKey() ? "A key is already saved." : "No key saved yet.");

            VBox box = new VBox(10, keyField, status);
            dialog.getDialogPane().setContent(box);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            Optional<ButtonType> result = dialog.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                AiService.setApiKey(keyField.getText());
            }
        });

        contextMenu.getItems().addAll(refreshItem, adjustVolume,changeLocationItem , askAI, setApiKeyItem, closeItem);

        rootPane.setOnContextMenuRequested(e -> {
            contextMenu.show(rootPane, e.getScreenX(), e.getScreenY());
        });
        
    }
    
    private void setupMouseInteractions() {
        
        rootPane.setOnMousePressed(e -> {
            if (e.getButton() == MouseButton.PRIMARY) {
                deltaX = e.getSceneX();
                deltaY = e.getSceneY();
                
                iniX = e.getScreenX();
                iniY = e.getScreenY();
            }
        });

        rootPane.setOnMouseDragged(e -> {
            if (e.getButton() == MouseButton.PRIMARY) {
                Stage stage = (Stage) rootPane.getScene().getWindow();
                stage.setX(e.getScreenX() - deltaX);
                stage.setY(e.getScreenY() - deltaY);
            }
        });

        rootPane.setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.PRIMARY) {
                double moveX = Math.abs(e.getScreenX() - iniX);
                double moveY = Math.abs(e.getScreenY() - iniY);
                
                if (moveX <= 5 && moveY <= 5) {
                    if (wStage.isShowing()) {
                        wStage.hide();
                    } else {
                        wStage.show();
                    }
                }
            }
        });
    }
    

    private void setupScrollZoom() {
        final double SCALE_FACTOR = 1.1;
        final double MIN_SCALE = 0.3;
        final double MAX_SCALE = 3.0;

        final double[] originalSize = {-1, -1};
        final double[] currentScale = {1.0};

        rootPane.setOnScroll(e -> {
            Stage stage = (Stage) rootPane.getScene().getWindow();

            if (originalSize[0] == -1) {
                originalSize[0] = stage.getWidth();
                originalSize[1] = stage.getHeight();
            }

            if (e.getDeltaY() > 0) {
                currentScale[0] = Math.min(MAX_SCALE, currentScale[0] * SCALE_FACTOR);
            } else {
                currentScale[0] = Math.max(MIN_SCALE, currentScale[0] / SCALE_FACTOR);
            }

            javafx.scene.transform.Scale scale = new javafx.scene.transform.Scale(
                currentScale[0], currentScale[0], 0, 0
            );
            rootPane.getTransforms().setAll(scale);

            stage.setWidth(originalSize[0] * currentScale[0]);
            stage.setHeight(originalSize[1] * currentScale[0]);
        });
    }
}
