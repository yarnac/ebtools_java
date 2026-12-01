package com.eb.appsfx.aiplayground.app;

import com.eb.appsfx.aiplayground.gui.AiCodeGeneratorFrameFx;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import com.eb.fxbase.gui.GuiDecoratorToolBarsFx;
import com.eb.fxbase.gui.GuiPersister;
import com.eb.fxbase.gui.IC;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.Getter;

public class AiCodeGeneratorViewCtrl {

    @Getter
    private final IniFile myIniFile;
    @Getter
    private AiCodeGeneratorFrameFx view;
    @Getter
    private final Stage stage;

    public AiCodeGeneratorViewCtrl(Stage stage) {
        myIniFile = IniFileProvider.createIniFile("AiCodeGenerator.ini");
        this.stage = stage;

        view = new AiCodeGeneratorFrameFx();
        stage.setScene(new Scene(view.createGridPane(), 520, 450));
        stage.setTitle("Ai-Playground FX");

        GuiDecoratorToolBarsFx decorator = new GuiDecoratorToolBarsFx();

        decorator.registerContainer("Main", view.getToolBarMain());
        decorator.addOpenFileNamesToolbarButton("Open IniFile", myIniFile.getFileName());

        decorator.registerContainer("Code", view.getToolBarSplitPane());
        decorator.addToolbarButton("Generate Code", IC.PLAY, ()->{});


        decorator.registerContainer("Code2", view.getToolBarCode2());
        decorator.addToolbarButton("Generate Code", IC.BOX_FLOW_2, ()->{});

        GuiPersister guiPersister = new GuiPersister(myIniFile, "Einstellungen", this.stage);
        guiPersister.registerStage("MainWindow", stage,600,600);
        guiPersister.registerStage("CodeGenWindow", stage,600,600);
        guiPersister.registerControl("CodeGenNamespace", view.getEdNamespace());
        guiPersister.registerControl("CodeGenTarget", view.getEdTargetDir());
        guiPersister.registerControl("CodeGenSplit", view.getSplitPane());
        stage.show();
    }

    public void setCode(String outputText) {
        view.getEdCode().setText(outputText);
    }
}
