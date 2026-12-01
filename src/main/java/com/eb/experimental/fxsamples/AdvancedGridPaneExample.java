package com.eb.experimental.fxsamples;


import com.eb.fxbase.gui.GridAdapterFX;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;



public class AdvancedGridPaneExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(50);
        col1.setPrefWidth(75);
        col1.setMaxWidth(200);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS); // Nimmt den verfügbaren Platz ein

        grid.getColumnConstraints().addAll(col1, col2);

        GridAdapterFX adapter = new GridAdapterFX(grid);
        adapter.addGridRow(new Label("Namespace"), new TextField());
        adapter.addGridRow(new Label("Target"), new TextField());

        SplitPane splitPane = new SplitPane(new TextArea(), new TextArea());
        splitPane.setOrientation(Orientation.VERTICAL);

        adapter.addNodeWithToolbar("Code", new ToolBar(), splitPane);
        adapter.addNodeWithToolbar(new ToolBar(), new TextArea());


        Button saveButton = new Button("Speichern");
        Button cancelButton = new Button("Abbrechen");

        HBox buttonBox = new HBox(10, saveButton, cancelButton);
        buttonBox.setSpacing(5);
        buttonBox.setAlignment(Pos.CENTER);
        adapter.addGridRow(buttonBox);

        Scene scene = new Scene(grid, 800, 900);
        primaryStage.setTitle("Erweitertes GridPane Beispiel");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
