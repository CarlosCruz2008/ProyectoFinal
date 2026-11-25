package com.mycompany.proyectopoo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.stage.Modality;


public class App extends Application {

    private static Scene scene;
    public static Stage stage;

    @Override
    public void start(Stage primaryStage) throws IOException {
    stage = primaryStage;
    scene = new Scene(loadFXML("PantallaPrincipal"));
    stage.setScene(scene);
    stage.setResizable(false);
    stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
        stage.sizeToScene();   
        stage.centerOnScreen();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
    
    static void AbrirVentanaEncima(String fxml) throws IOException {
        Parent root = loadFXML(fxml);

        Stage ventana = new Stage();
        ventana.initOwner(stage);                         
        ventana.initModality(Modality.APPLICATION_MODAL); 
        ventana.setScene(new Scene(root));
        ventana.setResizable(false);
        ventana.show();                                   
    }

}