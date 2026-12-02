package com.eb.fxbase.gui.fxbuilder;
import javafx.geometry.Orientation;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.GridPane;


public class SplitPaneBuilder implements ContainerBuilder {
    private SplitPane splitPane;
    private ContainerBuilder parentBuilder;

    public SplitPaneBuilder() {
        this.splitPane = new SplitPane();
        this.splitPane.setOrientation(Orientation.VERTICAL);
    }

    public SplitPaneBuilder setParentBuilder(ContainerBuilder parentBuilder) {
        this.parentBuilder = parentBuilder;
        return this;
    }

    public GridPaneBuilder addGridPane() {
        GridPaneBuilder gridPaneBuilder = new GridPaneBuilder();
        gridPaneBuilder.setParentBuilder(this);
        return gridPaneBuilder;
    }

    @Override
    public ContainerBuilder buildAndContinue() {
        if (parentBuilder != null) {
            // Übergebe das SplitPane an den Parent-Builder
            parentBuilder.receiveSplitPane(splitPane);
        }
        return parentBuilder;
    }

    /**
     * Wird vom MyGridPaneBuilder aufgerufen, um das GridPane an den Parent zu übergeben
     */
    public void receiveGridPane(GridPane gridPane) {
        // Hier könnten wir das GridPane in den SplitPane einfügen
        // Für die einfache Version fügen wir es einfach hinzu
        // In einer echten Implementierung müssten wir wissen, ob es sich um eine
        // horizontale oder vertikale Aufteilung handelt
        splitPane.getItems().add(gridPane);
    }

    /**
     * Wird vom SplitPaneBuilder aufgerufen, um das SplitPane an den Parent zu übergeben
     */
    public void receiveSplitPane(SplitPane splitPane) {
        // Diese Methode wird vom SplitPaneBuilder aufgerufen
        this.splitPane.getItems().add(splitPane);
    }

    /**
     * Liefert das gebaute SplitPane (nur für direkten Zugriff)
     */
    public SplitPane build() {
        return splitPane;
    }


}
