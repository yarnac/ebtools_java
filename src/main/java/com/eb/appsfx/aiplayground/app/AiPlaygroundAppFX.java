package com.eb.appsfx.aiplayground.app;

import javafx.application.Application;
import javafx.stage.Stage;

public class AiPlaygroundAppFX extends Application {

    @Override
    public void start(Stage stage) {
        AiPlaygroundViewCtrl ctrl = new AiPlaygroundViewCtrl(stage);
    }



    public static void main(String[] args) {
        launch(args);
    }
}
