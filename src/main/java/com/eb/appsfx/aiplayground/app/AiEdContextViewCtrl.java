package com.eb.appsfx.aiplayground.app;

import com.eb.appsfx.aiplayground.gui.*;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import com.eb.fxbase.gui.GuiDecoratorToolBarsFx;
import com.eb.fxbase.gui.GuiPersister;
import com.eb.fxbase.gui.IC;
import com.eb.model.aichat.domain.chat.AiContextProvider;
import com.eb.model.aichat.domain.context.Context;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.stage.Stage;

import javax.swing.*;

public class AiEdContextViewCtrl {
    private static final Runnable NOACTION = ()->{};
    private final IniFile myIniFile;
    private final Stage stage;
    private AiEdContextFrameFx view;

    public AiEdContextViewCtrl(Stage primaryStage) {

        myIniFile = IniFileProvider.createIniFile("AiEdContextFx.ini");
        this.stage = primaryStage;
        initializeView();

        GuiPersister persister = new GuiPersister(myIniFile, "Einstellungen", primaryStage);
        persister.registerStage("MainStage", primaryStage, 600,600);
        persister.registerControl("SplitPaneTree", view.getSplitPane());

        registerTreeEvents();

        GuiDecoratorToolBarsFx guiDecoratorToolBarsFx = new GuiDecoratorToolBarsFx();
        guiDecoratorToolBarsFx.registerContainer("Main", view.getToolBarMain());
        guiDecoratorToolBarsFx.addToolbarButton("Switch Orientation", IC.NEXT, this::switchOrientation);


        guiDecoratorToolBarsFx.registerContainer("Tree", view.getToolBarSplitPane());
        guiDecoratorToolBarsFx.addToolbarButton("New Context", IC.NEXT,NOACTION);
        guiDecoratorToolBarsFx.addToolbarButton("Delete Context", IC.DELETE_RED, NOACTION);
        transferContextListToTree();


        Scene scene = new Scene(view.getGridPane(), 520, 450);
        scene.getStylesheets().add(getClass().getResource("/tree-style.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/splitpane-style.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/textarea-style.css").toExternalForm());

        stage.setScene(scene);

        stage.setTitle("Ed-Context FX");
        stage.show();
    }

    private void switchOrientation() {

        if (view.getSplitPane().getOrientation() == Orientation.VERTICAL) {
            view.getSplitPane().setOrientation(Orientation.HORIZONTAL);
        }
        else  {
            view.getSplitPane().setOrientation(Orientation.VERTICAL);
        }
    }

    private void registerTreeEvents() {
        // Add selection handler
        view.getContextTreeView().setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                handleSelectedTreeItem();
            }
        });
    }

    private void transferContextListToTree() {
        ContextTreeItem treeItem = ContextTreeBuilderFx.createTreeModel(AiContextProvider.getAvailableContexts());

        TreeView<ContextTreeNode> treeView = view.getContextTreeView();
        // CSS-Stil für Abstände

        treeView.getStyleClass().add("custom-tree-view");


        view.getContextTreeView().setStyle(
                """
                 -fx-padding: 0px; 
                 -fx-background-color: white;
                 """);

// Für die Zellen

        view.getContextTreeView().setRoot((TreeItem) treeItem);
        expandAll();
        treeItem.setExpanded(true);
    }

    public void expandAll() {
        ContextTreeItem root = (ContextTreeItem) view.getContextTreeView().getRoot();
        if (root != null) {
            expandStream(root);
        }
    }

    private void expandStream(TreeItem<?> item) {
        item.setExpanded(true);
        item.getChildren().forEach(this::expandStream);
    }

    private void handleSelectedTreeItem() {
        // This method will be called when a tree item is selected
        TreeItem<ContextTreeNode> selectedItem = view.getContextTreeView().getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            ContextTreeNode node = (ContextTreeNode) selectedItem.getValue();
            // ContextTreeItem item = selectedItem.getValue();
            view.setContextName(node.getName());
            view.setContextPath(node.getPath());
            Context context = node.getContext();
            String prompt = context != null ? context.getContextString() : "";
            view.setPrompt(prompt);
        }
    }


    private void initializeView() {
        view = new AiEdContextFrameFx(stage);
    }
}