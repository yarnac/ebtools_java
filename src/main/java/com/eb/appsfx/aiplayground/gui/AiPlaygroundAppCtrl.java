package com.eb.appsfx.aiplayground.gui;

import com.eb.appsfx.ebwoerterbuch.gui.WbPanelViewFx;
import com.eb.appsfx.ebwoerterbuch.gui.WbTreeCtrl;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import com.eb.fxbase.gui.GuiPersister;
import com.eb.model.woerterbuch.tobj.nodes.WbTreeNode;
import javafx.scene.Scene;
import javafx.scene.control.TreeView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import lombok.Getter;

public class AiPlaygroundAppCtrl {

    private final IniFile myIniFile;
    private TreeView<WbTreeNode> treeView;
    @Getter
    private AiPlaygroundViewFx view;
    private AiChatCtrl aiChatCtrl;
    private final Stage stage;

    public AiPlaygroundAppCtrl(Stage stage) {
        myIniFile = IniFileProvider.createIniFile("AiPlaygroundFx.ini");
        this.stage = stage;
        initializeView();

        aiChatCtrl = new AiChatCtrl(view.getAiChatUi());

        GuiPersister guiPersister = new GuiPersister(myIniFile, "GuiEinstellungen", stage);
        guiPersister.registerStage("Stage", this.stage, 520,450);
        guiPersister.registerControl("SplitMain", getView().getSplitPane());
        guiPersister.registerControl("SplitIO", getView().getSplitPaneInOut());

        BorderPane root = new BorderPane(getView());
        stage.setScene(new Scene(root, 520, 450));
        stage.setTitle("Ai-Playground FX");
        stage.show();

    }

    private void initializeView() {
        view = new AiPlaygroundViewFx(stage);
    }

}
