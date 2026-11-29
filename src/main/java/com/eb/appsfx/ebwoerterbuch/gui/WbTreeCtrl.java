package com.eb.appsfx.ebwoerterbuch.gui;

import com.eb.appsfx.ebwoerterbuch.gobj.Vokabel;
import com.eb.appsfx.ebwoerterbuch.model.VokabelNode;
import com.eb.appsfx.ebwoerterbuch.model.nodes.MeaningNode;
import com.eb.appsfx.ebwoerterbuch.model.nodes.WbTreeNode;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.function.Consumer;

public class WbTreeCtrl {

    @Getter
    private final TreeView<WbTreeNode> treeView  = new TreeView<>();
    @Setter
    private Consumer<WbTreeNode> treeNodeSelectedAction;
    private TreeItem<WbTreeNode> selectedItem;
    private boolean ignoreChanges;
    private HashSet<Object> vokabelnSet;


    public WbTreeCtrl() {
        initializeTreeView();
        registerTreeEvents();
    }

    private void registerTreeEvents() {

        treeView.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, old, selected) -> {
                    if (ignoreChanges) {
                        return;
                    }
                    selectedItem = selected;
                    if (selected == null || treeNodeSelectedAction==null)
                        return;

                    treeNodeSelectedAction.accept(selected.getValue());
                });
    }

    public void appendVokabelnToSelectedTreeItem(List<Vokabel> v) {

        if (selectedItem == null || selectedItem.getChildren().size() > 0) {
            return;
        }
        ignoreChanges = true;

        try {
            appendVokabelnToItem(v, selectedItem);
        }
        finally {
            ignoreChanges = false;
        }
    }

    private TreeItem<WbTreeNode> replace(TreeItem<WbTreeNode> x, TreeItem<WbTreeNode> y, TreeItem<WbTreeNode> vokabelItem) {
        return (y == x) ? vokabelItem : y;
    }

    private TreeItem<WbTreeNode> createVokabelItem(Vokabel v) {
        VokabelNode vokabelNode = new VokabelNode(v);
        TreeItem<WbTreeNode> vokabelItem = new TreeItem<>(vokabelNode);
        for (String bed : v.getBedeutungen()) {
            vokabelItem.getChildren().add(new TreeItem<>(new MeaningNode(bed, vokabelNode)));
        }
        return vokabelItem;
    }



    private void initializeTreeView() {
        // TreeView
        treeView.setCellFactory(tv -> new WbVokabelTreeCell());
        treeView.setShowRoot(false);
        Vokabel v = new Vokabel("root", List.of("Wurzel"));
        WbTreeNode item = new VokabelNode(v);
        TreeItem<WbTreeNode> root = new TreeItem<>(item);
        treeView.setRoot(root);   // leeres Root
        treeView.setPrefWidth(450);
    }

    public String getSelectedNodeLabel() {
        if (selectedItem == null)
            return "";
        return selectedItem.getValue().label();
    }
    
    // ── Vokabeln im Baum anzeigen ───────────────────────────
    public void showVokabeln(List<Vokabel> vokabelListe) {

        vokabelnSet = new HashSet<>();
        ObservableList<TreeItem<WbTreeNode>> items = FXCollections.observableArrayList();

        for (Vokabel vokabel : vokabelListe) {
            if (vokabelnSet.contains(vokabel))
                continue;
            vokabelnSet.add(vokabel);

            VokabelNode vokabelNode = new VokabelNode(vokabel);
            TreeItem<WbTreeNode> vokabelItem = new TreeItem<>(vokabelNode);

            // Bedeutung-Knoten als Kinder
            for (String bed : vokabel.getBedeutungen()) {
                TreeItem<WbTreeNode> item = createE(bed, vokabelNode);
                vokabelItem.getChildren().add(item);
            }

            items.add(vokabelItem);
            vokabelItem.setExpanded(true);
        }

        TreeItem<WbTreeNode> root = treeView.getRoot();
        root.getChildren().setAll(items);


        // expandAll – ersetzt die Swing-Expand-Logik
        /*
        treeView.getExpandedItems().setAll(items);
        treeView.autoscroll();
         */
    }

    private static TreeItem<WbTreeNode> createE(String bed, VokabelNode vokabelNode) {
        return new TreeItem<>(new MeaningNode(bed, vokabelNode));
    }


    /**
     * Rekursives Anhängen (wird aus WbPanelCtrlFx.nodeSelected aufgerufen).
     * Ersetzt appendVokabelToNode + expandAll(TreeNode).
     */
    public void appendVokabelnToItem(List<Vokabel> vokabelListe, TreeItem<WbTreeNode> parentItem) {
        ObservableList<TreeItem<WbTreeNode>> children = parentItem.getChildren();

        for (Vokabel vokabel : vokabelListe) {
            if (vokabelnSet.contains(vokabel))
                continue;
            vokabelnSet.add(vokabel);

            WbTreeItem vokabelItem = new WbTreeItem(vokabel);
            for (String bed : vokabel.getBedeutungen()) {
                vokabelItem.getChildren().add(new WbTreeItem(bed, vokabelItem.getValue()));
            }
            children.add(vokabelItem);
            vokabelItem.setExpanded(true);
        }
        parentItem.setExpanded(true);
        // treeView.autoscroll();
    }

    public WbTreeNode getSelectedNodeParent() {
        if (selectedItem == null)
            return null;
        TreeItem<WbTreeNode> parent = selectedItem.getParent();
        if (parent==null)
            return null;
        return parent.getValue();
    }
}
