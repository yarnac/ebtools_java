package com.eb.appsfx.aiplayground.app;

import com.eb.appsfx.aiplayground.gui.AiChatCtrl;
import com.eb.appsfx.aiplayground.gui.AiPlaygroundViewFx;
import com.eb.base.ai_service.llm_client.infrastructure.LlmModel;
import com.eb.base.ai_service.llm_client.infrastructure.LlmModelProvider;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import com.eb.fxbase.gui.GuiDecoratorEventsFx;
import com.eb.fxbase.gui.GuiDecoratorToolBarsFx;
import com.eb.fxbase.gui.GuiPersister;
import com.eb.fxbase.gui.IC;
import com.eb.model.woerterbuch.tobj.nodes.WbTreeNode;
import javafx.scene.Scene;
import javafx.scene.control.TreeView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import lombok.Getter;

import java.util.List;

public class AiPlaygroundAppCtrl {

    private final IniFile myIniFile;
    private TreeView<WbTreeNode> treeView;
    @Getter
    private AiPlaygroundViewFx view;
    private AiChatCtrl aiChatCtrl;
    private final Stage stage;
    private LlmModel model;

    public AiPlaygroundAppCtrl(Stage stage) {
        myIniFile = IniFileProvider.createIniFile("AiPlaygroundFx.ini");
        this.stage = stage;
        initializeView();

        GuiDecoratorToolBarsFx decorator = new GuiDecoratorToolBarsFx();
        decorator.registerContainer("MainToolbar", view.getToolbarMain());
        decorator.addOpenFileNamesToolbarButton("Open IniFile", myIniFile.getFileName());

        aiChatCtrl = new AiChatCtrl(view.getAiChatUi());

        GuiPersister guiPersister = new GuiPersister(myIniFile, "GuiEinstellungen", stage);
        guiPersister.registerStage("Stage", this.stage, 520,450);
        guiPersister.registerControl("SplitMain", getView().getSplitPane());


        aiChatCtrl.registerAtGuiPersister(guiPersister);


        BorderPane root = new BorderPane(getView());
        stage.setScene(new Scene(root, 520, 450));
        stage.setTitle("Ai-Playground FX");
        stage.show();

    }

    private void setModel(LlmModel m) {
        model = m;
        aiChatCtrl.setModel(m);

    }

    private void initializeView() {
        view = new AiPlaygroundViewFx(stage);
    }

}
