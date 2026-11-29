package com.eb.appsfx.ebwoerterbuch.gui;

import com.eb.appsfx.ebwoerterbuch.gobj.Vokabel;
import com.eb.appsfx.ebwoerterbuch.model.VokabelNode;
import com.eb.appsfx.ebwoerterbuch.model.nodes.MeaningNode;
import com.eb.appsfx.ebwoerterbuch.model.nodes.WbTreeNode;
import javafx.scene.control.TreeItem;

/**
 * Ersetzt DefaultMutableTreeNode + setUserObject.
 *
 * Zweierlei Knoten:
 *   • Vokabel-Knoten  (Zweig, hat Kinder = Bedeutungen)
 *   • Bedeutung-Knoten (Blatt, enthält den Begriffs-Text)
 */
public class WbTreeItem extends TreeItem<WbTreeNode> {

    private final WbTreeNode node;      // null bei Bedeutung-Knoten

    // ── Vokabel-Knoten (Zweig) ──
    public WbTreeItem(WbTreeNode node) {
        super(node);
        this.node = node;
    }

    public WbTreeItem(Vokabel vokabel) {
        super(new VokabelNode(vokabel));
        this.node = getValue();
    }

    public WbTreeItem(String bed, WbTreeNode vn) {
        super(new MeaningNode(bed, vn));
        this.node = getValue();

    }


    public boolean isVokabel()   { return node instanceof VokabelNode; }
    public boolean isMeaning()   { return node instanceof MeaningNode;  }
    public Vokabel getVokabel()  { return node instanceof VokabelNode vn ? vn.getVokabel() : null; }
    public String  getMeaning()  { return node instanceof VokabelNode vn ? vn.getVokabel().getBedeutungenString() : node.label();}

    /**
     * Ersetzt node.toString() aus dem Swing-Code.
     * Für Bedeutung-Knoten: der Begriffs-Text.
     * Für Vokabel-Knoten:   das Wort.
     */
    @Override
    public String toString() {
        return getMeaning();
    }
}
