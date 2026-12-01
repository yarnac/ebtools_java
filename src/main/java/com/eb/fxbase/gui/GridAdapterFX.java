package com.eb.fxbase.gui;

import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

public class GridAdapterFX {
    GridPane grid;
    private int actRow = 0;

    public GridAdapterFX(GridPane grid) {
        this.grid = grid;
        grid.setHgap(4);
        grid.setVgap(4);
    }

    public void addGridRow(Node node) {
        GridPane.setColumnSpan(node, 2);

        if (node instanceof TextArea area) {
            GridPane.setVgrow(area, Priority.ALWAYS);
        } else if (node instanceof SplitPane splitPane) {
            GridPane.setVgrow(splitPane, Priority.ALWAYS);
        }
        grid.add(node, 0, actRow++);
    }

    public void addGridRow(Node node1, Node node2) {
        grid.add(node1, 0, actRow);
        grid.add(node2, 1, actRow++);
        if (node2 instanceof TextArea area) {
            GridPane.setVgrow(area, Priority.ALWAYS);
        } else if (node2 instanceof SplitPane splitPane) {
            GridPane.setVgrow(splitPane, Priority.ALWAYS);
        }
    }

    public void addNodeWithToolbar(String input, ToolBar toolBar, Node input1) {
        addGridRow(new Label(input), toolBar);
        addGridRow(new Label(""), input1);

    }

    public void addNodeWithToolbar(ToolBar toolBar, Node input1) {
        toolBar.getItems().add(new Button("Button"));
        addGridRow(toolBar);
        addGridRow(input1);

    }
}
