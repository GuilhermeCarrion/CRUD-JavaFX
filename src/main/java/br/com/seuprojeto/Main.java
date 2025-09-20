package br.com.seuprojeto;

import br.com.seuprojeto.views.ClienteView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        ClienteView clienteView = new ClienteView();
        clienteView.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
