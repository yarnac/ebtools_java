package com.eb.appsfx.ebwoerterbuch.gui;

import com.eb.model.woerterbuch.domain.Vokabel;
import com.eb.model.woerterbuch.tobj.VokabelNode;
import com.eb.model.woerterbuch.tobj.nodes.WbTreeNode;
import javafx.scene.control.Label;
import javafx.scene.control.TreeCell;

/**
 * Rendern von Vokabel- und Bedeutung-Knoten.
 *
 *   Vokabel-Knoten  →  Wort fett, ggf. Anzahl Bedeutungen
 *   Bedeutung-Knoten →  Text normal, leicht eingerückt
 */
public class WbVokabelTreeCell extends TreeCell<WbTreeNode> {

    private final Label label = new Label();

    @Override
    protected void updateItem(WbTreeNode item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        if (item.isMeaning()) {
            // ── Blatt: Bedeutung ──
            label.setText(item.label());
            label.setStyle("-fx-font-weight: normal; -fx-text-fill: #333;");
        } else {
            // ── Zweig: Vokabel ──
            Vokabel v = ((VokabelNode) item).getVokabel();
            String bed = v != null && v.getBedeutungen() != null
                    ? v.getBedeutungen().size() + " Bed."
                    : "";
            label.setText(v != null ? v.getWort() : "");
            label.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        }

        setGraphic(label);
        setText(null);
    }
}
