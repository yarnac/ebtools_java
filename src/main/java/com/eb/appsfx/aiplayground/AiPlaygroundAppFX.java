package com.eb.appsfx.aiplayground;

import com.eb.appsfx.aiplayground.gui.AiPlaygroundAppCtrl;
import com.eb.appsfx.ebwoerterbuch.gui.WbAppCtrl;
import javafx.application.Application;
import javafx.stage.Stage;

public class AiPlaygroundAppFX extends Application {

    @Override
    public void start(Stage stage) {
        AiPlaygroundAppCtrl ctrl = new AiPlaygroundAppCtrl(stage);
    }



    public static void main(String[] args) {
        launch(args);
    }
}
