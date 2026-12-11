package com.folium;
import com.folium.util.Dados;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{

    @Override
    public void start(Stage stage) throws Exception{
        // Precisa existir pelo menos um usuário para conseguir fazer login
        Dados.getUsuarios().criarUsuariosPadraoSeVazio();

        Parent root = FXMLLoader.load(getClass().getResource("/com/folium/view/Login.fxml"));

        Scene cena = new Scene(root, 980, 640);
        stage.setTitle("FOLIUM");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(cena);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
