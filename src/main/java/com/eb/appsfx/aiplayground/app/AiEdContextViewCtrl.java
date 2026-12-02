package com.eb.appsfx.aiplayground.app;

import com.eb.appsfx.aiplayground.gui.AiEdContextFrameFx;
import com.eb.appsfx.aiplayground.gui.AiPlaygroundViewFx;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AiEdContextViewCtrl {
    private final IniFile myIniFile;
    private final Stage stage;
    private AiEdContextFrameFx view;

    public AiEdContextViewCtrl(Stage primaryStage) {

        myIniFile = IniFileProvider.createIniFile("AiEdContextFx.ini");
        this.stage = primaryStage;
        initializeView();
        stage.setScene(new Scene(view.createGridPane(), 520, 450));
        stage.setTitle("Ai-Ed-Context FX");

        stage.show();
    }

    private void initializeView() {
        view = new AiEdContextFrameFx(stage);
    }
}
