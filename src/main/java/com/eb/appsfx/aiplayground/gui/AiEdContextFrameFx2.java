package com.eb.appsfx.aiplayground.gui;

import com.eb.fxbase.gui.GridAdapterFX;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;
import lombok.Getter;

import static javafx.application.Application.launch;

@Getter
public class AiEdContextFrameFx2 {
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

    public AiEdContextFrameFx2(Stage primaryStage) {
        
    }


    public GridPane createGridPane() {

        gridPane = new GridPane();
        gridPane.setPadding(new Insets(15));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(85);
        col1.setPrefWidth(85);
        col1.setMaxWidth(200);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS); // Nimmt den verfügbaren Platz ein

        gridPane.getColumnConstraints().addAll(col1, col2);

        edNamespace = new TextField();
        edTargetDir = new TextField();
        edCode = new TextArea();
        edCode2 = new TextArea();

        GridAdapterFX adapter = new GridAdapterFX(gridPane);
        toolBarMain = new ToolBar();
        adapter.addGridRow(toolBarMain);
        SplitPane pane = new SplitPane(new TreeView(), new TextArea());
        pane.setOrientation(Orientation.VERTICAL);
        adapter.addGridRow(pane);
        adapter.addGridRow(new Label("Namespace"), edNamespace);
        adapter.addGridRow(new Label("Target"), edTargetDir);

        BorderPane borderPane = new BorderPane();
        toolBarCode2 = new ToolBar();
        borderPane.setTop(toolBarCode2);
        borderPane.setCenter(edCode2);

        splitPane = new SplitPane(edCode, borderPane);
        splitPane.setOrientation(Orientation.VERTICAL);
        toolBarSplitPane = new ToolBar();

        adapter.addNodeWithToolbar("Code", toolBarSplitPane, splitPane);

        return gridPane;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
