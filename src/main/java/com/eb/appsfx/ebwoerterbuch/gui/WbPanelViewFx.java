package com.eb.appsfx.ebwoerterbuch.gui;

import com.eb.appsfx.ebwoerterbuch.model.nodes.WbTreeNode;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToolBar;
import javafx.scene.control.TreeView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import lombok.Getter;

/**
 * JavaFX-Pendant zu WbPanelView (Swing).
 *
 * Layout:
 * ┌──────────────────────────────────────────┐
 * │  ToolBar „Main"  (horizontal, oben)      │
 * ├──────────────────────────────────────────┤
 * │  HBox: ToolBar „Word" + edWort           │
 * ├──────────────────────────────────────────┤
 * │  TreeView<TreeItem<Vokabel>>             │
 * │  (dominante Fläche)                      │
 * ├──────────────────────────────────────────┤
 * │  HBox: edText2 (TextArea) │ ToolBar „Vokabeln" (vertikal) │
 * └──────────────────────────────────────────┘
 */
@SuppressWarnings("nls")
public class WbPanelViewFx extends BorderPane {

    // ── UI-Komponenten ──────────────────────────────────────
    @Getter
    private final TextArea edDefinitionsText = new TextArea();
    @Getter
    private final TreeView<WbTreeNode> treeView;
    @Getter
    private final ToolBar toolbarMain   = new ToolBar();
    @Getter
    private final ToolBar toolbarDefinitionsText = new ToolBar();
    @Getter
    private final ToolBar toolBarWord   = new ToolBar();
    @Getter
    private SplitPane splitPane;

    // ── Konstruktoren ───────────────────────────────────────
    public WbPanelViewFx(TreeView<WbTreeNode> treeView) {
        this.treeView = treeView;
        initializeLayout();
    }

    // ── Layout ──────────────────────────────────────────────
    private void initializeLayout() {


        // edText2: Definitionsbereich
        edDefinitionsText.setPrefRowCount(5);
        edDefinitionsText.setPrefColumnCount(40);
        edDefinitionsText.setFont(Font.font("Courier New", 13));

        HBox.setHgrow(edDefinitionsText, Priority.ALWAYS);

        // vertikal orientierte ToolBar
        toolbarDefinitionsText.setOrientation(Orientation.VERTICAL);

        HBox wordRow = new HBox(toolBarWord);

        VBox center = new VBox(wordRow, treeView);
        center.setPadding(new Insets(4));
        VBox.setVgrow(treeView, Priority.ALWAYS);

        // ── Unten: Definitionstext + Vokabeln-ToolBar ──
        HBox bottom = new HBox(edDefinitionsText, toolbarDefinitionsText);
        bottom.setPadding(new Insets(0, 4, 4, 4));
        bottom.setAlignment(Pos.BOTTOM_CENTER);

        splitPane = new SplitPane(center, bottom);
        splitPane.setOrientation(Orientation.VERTICAL);

        // ── BorderPane ──
        setTop(toolbarMain);
        setCenter(splitPane);
        //setBottom(bottom);
    }



    // ── Public API (1:1 zu WbPanelView, Typen angepasst) ────

    public String getDefinition()      { return edDefinitionsText.getText(); }
    public void setDefinitionsText(String s) { edDefinitionsText.setText(s); }


}
