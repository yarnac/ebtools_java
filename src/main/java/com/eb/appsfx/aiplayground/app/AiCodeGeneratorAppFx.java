package com.eb.appsfx.aiplayground.app;

import javafx.application.Application;
import javafx.stage.Stage;
import lombok.Getter;

@Getter
public class AiCodeGeneratorAppFx extends Application {

    @Override
    public void start(Stage primaryStage) {
        new AiCodeGeneratorViewCtrl(primaryStage);
    }



    public static void main(String[] args) {
        launch(args);
    }
}
