package com.eb.appsfx.ebwoerterbuch.app;

import com.eb.appsfx.ebwoerterbuch.gui.WbAppCtrl;
import javafx.application.Application;
import javafx.stage.Stage;

public class WbAppFX extends Application {

    @Override
    public void start(Stage stage) {

        WbAppCtrl viewController = new WbAppCtrl(stage);
    }



    public static void main(String[] args) {
        launch(args);
    }
}
