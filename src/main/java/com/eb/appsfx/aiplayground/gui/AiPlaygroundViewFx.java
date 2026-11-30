package com.eb.appsfx.aiplayground.gui;

import javafx.geometry.Orientation;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import lombok.Getter;

public class AiPlaygroundViewFx  extends BorderPane {

    @Getter
    private final AiChatUi aiChatUi = new AiChatUi();
    Stage stage;
    @Getter
    private final ToolBar toolbarMain   = new ToolBar();
    @Getter
    private final SplitPane splitPane;
    @Getter
    private SplitPane splitPaneInOut;



    public AiPlaygroundViewFx(Stage stage) {
        this.stage = stage;

        TabPane tabPane = new TabPane();

        tabPane.getTabs().addAll(new Tab("Contexts"));

        splitPaneInOut = aiChatUi.getSplitPaneInOut();

        splitPane = new SplitPane(tabPane, splitPaneInOut);
        splitPane.setOrientation(Orientation.HORIZONTAL);

        setTop(toolbarMain);
        setCenter(splitPane);
    }



}
