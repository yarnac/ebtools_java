package com.eb.appsfx.aiplayground.app;

import com.eb.appsfx.aiplayground.gui.AiEdContextFrameFx;
import javafx.application.Application;
import javafx.stage.Stage;

public class AiEdContextAppFx extends Application {


    @Override
    public void start(Stage primaryStage) {
        new AiEdContextViewCtrl(primaryStage);
    }



    public static void main(String[] args) {
        launch(args);
    }
}
