package fr.utbm.ap4b;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage mainStage) throws IOException {
        //Attributs de l'application:
        mainStage.setTitle("Les Aventuriers de l'UTBM");

        //Scène de configuration:
        scene = new Scene(loadFXML("main"));
        mainStage.setScene(scene);

        //Launcer l'application:
        mainStage.show();
    }
    
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
