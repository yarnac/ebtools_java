package com.eb.appsfx.ebwoerterbuch.app;

import com.eb.appsfx.ebwoerterbuch.gui.WbPanelViewFx;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TreeView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class WbTestFrameApp extends Application {

    @Override
    public void start(Stage stage) {
        WbPanelViewFx view = new WbPanelViewFx(new TreeView());
        BorderPane root = new BorderPane(view);
        stage.setScene(new Scene(root, 520, 450));
        stage.setTitle("Wörterbuch – Smoke-Test");
        stage.show();
    }



    public static void main(String[] args) {
        launch(args);
    }
}
