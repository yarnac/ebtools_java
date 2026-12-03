package com.eb.fxbase.gui.fxbuilder;
// Korrigierte MyGridPaneBuilder Implementierung
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

public class GridPaneBuilder implements ContainerBuilder {
    private GridPane gridPane;
    private int columnCount;
    private int rowIndex = 0;
    private ContainerBuilder parentBuilder;

    public GridPaneBuilder() {
        this.gridPane = new GridPane();
        this.gridPane.setPadding(new Insets(10));
        this.gridPane.setHgap(0);
        this.gridPane.setVgap(2);
    }

    public GridPaneBuilder setVGap(int gap) {
        this.gridPane.setVgap(gap);
        return this;
    }

    public GridPaneBuilder setColumnCount(int columnCount) {
        this.columnCount = columnCount;
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(85);
        col1.setPrefWidth(85);
        //col1.setMaxWidth(200);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setMinWidth(85);
        col2.setPrefWidth(85);
        col2.setHgrow(Priority.ALWAYS); // Nimmt den verfügbaren Platz ein

        gridPane.getColumnConstraints().addAll(col1, col2);
        for (int i=2; i < columnCount; i++)
            gridPane.getColumnConstraints().add(col1);



        return this;
    }

    public GridPaneBuilder setParentBuilder(ContainerBuilder parentBuilder) {
        this.parentBuilder = parentBuilder;
        return this;
    }

    public GridPaneBuilder addRow(String text) {
        Label label = new Label(text);
        GridPane.setConstraints(label, 0, rowIndex, columnCount, 1);
        gridPane.add(label, 0, rowIndex);
        rowIndex++;
        return this;
    }

    public GridPaneBuilder addRow(Node control) {
        GridPane.setConstraints(control, 0, rowIndex, columnCount, 1);
        if (control instanceof TextArea || control instanceof SplitPane || control instanceof TreeView) {
            GridPane.setVgrow(control, Priority.ALWAYS);
        }
        gridPane.add(control, 0, rowIndex);
        rowIndex++;
        return this;
    }

    public GridPaneBuilder addRow(String text, Node control) {
        Label label = new Label(text);
        GridPane.setConstraints(label, 0, rowIndex, 1, 1);
        gridPane.add(label, 0, rowIndex);

        GridPane.setConstraints(control, 1, rowIndex, columnCount - 1, 1);
        if (control instanceof TextArea || control instanceof SplitPane) {
            GridPane.setVgrow(control, Priority.ALWAYS);
        }
        gridPane.add(control, 1, rowIndex);

        rowIndex++;
        return this;
    }

    public GridPaneBuilder addRow(String text, Node node1, Node node2) {
        Label label = new Label(text);
        GridPane.setConstraints(label, 0, rowIndex, 1, 1);
        gridPane.add(label, 0, rowIndex);

        GridPane.setConstraints(node1, 1, rowIndex, 1, 1);
        gridPane.add(node1, 1, rowIndex);

        GridPane.setConstraints(node2, 2, rowIndex, columnCount - 2, 1);
        gridPane.add(node2, 2, rowIndex);

        rowIndex++;
        return this;
    }

    public SplitPaneBuilder startSplitPane(SplitPane splitPane) {
        SplitPaneBuilder splitPaneBuilder = new SplitPaneBuilder(splitPane);
        splitPaneBuilder.setParentBuilder(this);
        return splitPaneBuilder;
    }

    @Override
    public ContainerBuilder buildAndContinue() {
        if (parentBuilder != null) {
            // Wenn ein Parent-Builder vorhanden ist, übergebe das GridPane
            parentBuilder.receiveGridPane(gridPane);
        }
        return parentBuilder;
    }

    @Override
    public void receiveGridPane(GridPane gridPane) {
        // Diese Methode wird vom SplitPaneBuilder aufgerufen - hier nichts tun
        // Das GridPane wird direkt an den Parent übergeben
    }

    @Override
    public void receiveSplitPane(SplitPane splitPane) {
        // Diese Methode wird vom SplitPaneBuilder aufgerufen - hier nichts tun
        // Das SplitPane wird direkt an den Parent übergeben
        addRow(splitPane);
    }

    /**
     * Liefert das gebaute GridPane (nur für direkten Zugriff)
     */
    public GridPane build() {
        return gridPane;
    }
}
