package src.main.java.com.folium;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{

    @Override
    public void start(Stage stage) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("/com/folium/view/Login.fxml"));

        Scene cena = new Scene(root);
        stage.setTitle("FOLIUM");
        stage.setScene(cena);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
