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
    private TextField edContextName = new TextField();
    private TextField edContextPath = new TextField();
    private TextArea edPrompt = new TextArea();
    private TextArea edPromptCompleted = new TextArea();
    private ToolBar toolBarMain = new ToolBar();
    private ToolBar toolBarSplitPane = new ToolBar();
    private SplitPane splitPane = new SplitPane();

    private TreeView<ContextTreeNode> contextTreeView = new TreeView<>();
    private GridPane gridPane;
    @Getter
    private ToolBar toolBarCode2;

    public AiEdContextFrameFx(Stage primaryStage) {


        
    }


    public GridPane getGridPane() {

        if (gridPane == null) {
            GridPaneBuilder gridPaneBuilder = new GridPaneBuilder();
            Node node = gridPaneBuilder
                    .setColumnCount(2)
                    .addRow(toolBarMain)
                    .setVGap(5)
                    .startSplitPane(splitPane)
                    .addGridPane()
                    .setColumnCount(2)
                    .addRow(toolBarSplitPane)
                    .addRow(contextTreeView)
                    .buildAndContinueWithSplitPaneBuilder()
                    .addGridPane()
                    .setColumnCount(2)
                    .setVGap(6)
                    .addRow("Name", edContextName)
                    .addRow("Path", edContextPath)
                    .addRow(createToolBar())
                    .addRow(edPrompt)
                    .buildAndContinue()
                    .buildAndContinue()
                    .build();

            gridPane = (GridPane) node;
        }

        return gridPane;


    }

    int icall = 1;
    private Node createToolBar() {
        ToolBar toolBar = new ToolBar();
        toolBar.getItems().add(new Label("Toolbar " + icall++));
        return toolBar;
    }


    public static void main(String[] args) {
        launch(args);
    }

    public void setContextName(String name) {
        edContextName.setText(name);
    }

    public void setContextPath(String path) {
        edContextPath.setText(path);
    }

    public void setPrompt(String contextString) {
        edPrompt.setText(contextString);
    }
}
