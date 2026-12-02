package com.eb.appsfx.aiplayground.gui;

import com.eb.fxbase.gui.fxbuilder.GridPaneBuilder;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import lombok.Getter;

import static javafx.application.Application.launch;

@Getter
public class AiEdContextFrameFx {
    private TextField edNamespace;
    private TextField edTargetDir;
    private TextArea edCode;
    private ToolBar toolBarMain;
    private ToolBar toolBarSplitPane;
    private SplitPane splitPane;
    private TextArea edCode2;
    private GridPane gridPane;
    @Getter
    private ToolBar toolBarCode2;

    public AiEdContextFrameFx(Stage primaryStage) {
        
    }


    public GridPane createGridPane() {

        GridPaneBuilder gridPaneBuilder = new GridPaneBuilder();
        Node node = gridPaneBuilder
                .setColumnCount(2)
                .addRow(createToolBar())
                .setVGap(5)
                .addRow("Namespace", new TextField(""))
                .addRow("Targetdir", new TextField(""))
                .startSplitPane()
                .addGridPane()
                .setColumnCount(2)
                .addRow(createToolBar())
                .addRow(new TextArea())
                .buildAndContinueWithSplitPaneBuilder()
                .addGridPane()
                .setColumnCount(2)
                .addRow(createToolBar())
                .addRow(new TextArea())
                .buildAndContinue()
                .buildAndContinue()
                .build();

        return (GridPane) node;
    }

    int icall = 1;
    private Node createToolBar() {
        ToolBar toolBar = new ToolBar();
        toolBar.getItems().add(new Label("Toolbar " + icall++));
        return toolBar;
    }

    public GridPane createGridPane2() {

        GridPaneBuilder gridPaneBuilder = new GridPaneBuilder();
        Node node = gridPaneBuilder
                .setColumnCount(3)
                .addRow(createToolBar())
                .startSplitPane()
                .addGridPane()
                .setColumnCount(3)
                .addRow("1. SplitFeld")
                .addRow(new TextArea())
                .buildAndContinueWithSplitPaneBuilder()
                .addGridPane()
                .setColumnCount(3)
                .addRow("2. SplitFeld")
                .addRow(new TextArea())
                .buildAndContinue()
                .buildAndContinue()
                .build();

        return (GridPane) node;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
