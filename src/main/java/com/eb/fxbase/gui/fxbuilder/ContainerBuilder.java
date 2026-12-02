package com.eb.fxbase.gui.fxbuilder;

import javafx.scene.Node;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.GridPane;

public interface ContainerBuilder {
    /**
     * Baut das aktuelle Element und übergibt es an den Eltern-Builder,
     * wenn einer vorhanden ist, und liefert dann den Parent-Builder zurück.
     * @return der Parent-Builder oder null, wenn kein Eltern-Builder vorhanden ist
     */
    ContainerBuilder buildAndContinue();

    /**
     * Wird vom Kind-Builder aufgerufen, um ein GridPane an den Eltern-Builder zu übergeben
     */
    void receiveGridPane(GridPane gridPane);

    /**
     * Wird vom Kind-Builder aufgerufen, um ein SplitPane an den Eltern-Builder zu übergeben
     */
    void receiveSplitPane(SplitPane splitPane);

    Node build();


    default SplitPaneBuilder buildAndContinueWithSplitPaneBuilder() {
        return (SplitPaneBuilder) buildAndContinue();
    }
}

