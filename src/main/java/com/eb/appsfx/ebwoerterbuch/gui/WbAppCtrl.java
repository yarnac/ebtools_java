package com.eb.appsfx.ebwoerterbuch.gui;

import com.eb.appsfx.ebwoerterbuch.gobj.Vokabel;
import com.eb.appsfx.ebwoerterbuch.gobj.WbDirection;
import com.eb.appsfx.ebwoerterbuch.gobj.WbManager;
import com.eb.appsfx.ebwoerterbuch.model.VokabelNode;
import com.eb.appsfx.ebwoerterbuch.model.nodes.WbTreeNode;
import com.eb.appsfx.ebwoerterbuch.tobj.searcher.SearcherPair;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import com.eb.fxbase.gui.*;
import javafx.application.Platform;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class WbAppCtrl {

    private final IniFile myIniFile;
    private TreeView<WbTreeNode> treeView;
    @Getter
    private WbPanelViewFx view;
    private  WbTreeCtrl wbTreeCtrl;
    private Stage stage;

    // Backward compat
    // ── Decorator ───────────────────────────────────────────
    private GuiDecoratorFx decorator = new GuiDecoratorFx();
    private WbManager wbManager;

    ComboBox<String> cbSprachen;
    ComboBox<WbDirection> cbRichtungen;
    ComboBox<SearcherPair<Vokabel>> cbSearcher;

    boolean ignoreChanges;
    private TextField edWort;


    public WbAppCtrl(Stage stage) {

        myIniFile = IniFileProvider.createIniFile("WbAppNew.ini");
        this.stage = stage;
        initializeView();

        GuiPersister guiPersister = new GuiPersister(myIniFile, "GuiEinstellungen", stage);
        guiPersister.registerStage("Stage", stage, 520,450);
        guiPersister.registerControl("cbSprache", cbSprachen);
        guiPersister.registerControl("cbRichtung", cbRichtungen);
        guiPersister.registerControl("cbSearcher", cbSearcher);
        guiPersister.registerControl("mainSplit", view.getSplitPane());

        BorderPane root = new BorderPane(getView());
        stage.setScene(new Scene(root, 520, 450));
        stage.setTitle("Wörterbuch – Smoke-Test");
        stage.show();
    }

    private void initializeView() {

        wbTreeCtrl = new WbTreeCtrl();
        wbTreeCtrl.setTreeNodeSelectedAction(this::treeNodeSelected);
        treeView = wbTreeCtrl.getTreeView();
        view = new WbPanelViewFx(treeView);
        wbManager = new WbManager();

        Platform.runLater(() -> edWort.requestFocus());
        GuiDecoratorToolBarsFx toolBars = decorator.toolBars();

        decorateMainToolBar(toolBars);
        decorateEingabeZeile();

        toolBars.registerContainer("Vokabeln", view.getToolbarDefinitionsText());
        view.getToolbarDefinitionsText().setOrientation(Orientation.VERTICAL);
        toolBars
                .addToolbarButton("Test", IC.EDITDOC, () -> System.out.println("Test geklickt"))
                .addToolbarButton("Test", IC.EDITDOC, () -> System.out.println("Test geklickt"));
    }

    private void decorateMainToolBar(GuiDecoratorToolBarsFx toolBars) {
        toolBars.registerContainer("Main",   view.getToolbarMain());

        toolBars.addOpenFileNamesToolbarButton("Open IniFile", myIniFile.getFileName());
        toolBars.addTopMostToggleButton(stage);

        cbSprachen = toolBars.addToolbarControl("Sprachen", new ComboBox<>(), 120.0);
        cbSprachen.getItems().addAll(wbManager.getSprachen());
        // cbSprachen.setValue(wbManager.getAktWbSession().getSprache());

        cbRichtungen = toolBars.addToolbarControl("A*B", new ComboBox<>(), 65.0);
        cbRichtungen.getItems().addAll(WbDirection.values());
        // cbRichtungen.setValue(WbDirection.A_Nach_B);

        cbSearcher = toolBars.addToolbarControl("Sprachen", new ComboBox<>(), 65.0);
        cbSearcher.getItems().addAll(wbManager.getAktWbSession().getSearcher());
        // cbSearcher.setValue(wbManager.getAktWbSession().getTheSearcher());

        GuiDecoratorEventsFx events = decorator.events();
        events
                .addChangedAction(cbSprachen, this::spracheChanged)
                .addChangedAction(cbRichtungen, this::wortChanged)
                .addChangedAction(cbSearcher, this::wortChanged);
    }

    private void decorateEingabeZeile() {
        GuiDecoratorToolBarsFx toolBars = decorator.toolBars();
        GuiDecoratorEventsFx events = decorator.events();

        toolBars.registerContainer("Word",   view.getToolBarWord());
        toolBars.addToolbarControl("Wort", getEdWort(),260);
        toolBars
                .addToolbarButton("Test", IC.EDITDOC, () -> System.out.println("Test geklickt"))
                .addToolbarButton("Suchen", IC.WORDS, this::showDummies);

        events
                .addChangedAction(edWort, this::wortChanged)
                .addChangedAction(view.getEdDefinitionsText(), this::definitionsTextChanged);
    }

    private void wortChanged() {
        if (ignoreChanges) {
            return;
        }
        String wort = edWort.getText();
        wbManager.getAktWbSession().setDirection(cbRichtungen.getValue());
        wbManager.getAktWbSession().setTheSearcher(cbSearcher.getValue());
        List<Vokabel> vokabeln = wbManager.getAktWbSession().fetchVokabeln(wort);
        wbTreeCtrl.showVokabeln(vokabeln);
    }

    private void spracheChanged() {
        try {
            ignoreChanges = true;
            wbManager.setWbSession(cbSprachen.getValue());
            wbTreeCtrl.showVokabeln(new ArrayList<>());

            cbSearcher.getItems().clear();
            cbSearcher.getItems().addAll(wbManager.getAktWbSession().getSearcher());
            cbSearcher.setValue(wbManager.getAktWbSession().getTheSearcher());
        }
        finally {
            ignoreChanges = false;
            wortChanged();
        }
    }

    private void definitionsTextChanged() {
    }

    private void treeNodeSelected(WbTreeNode wbTreeNode) {
        if (ignoreChanges) {
            return;
        }
        ignoreChanges = true;
        try {
            view.setDefinitionsText("");
            if (wbTreeNode != null) {
                if (wbTreeNode instanceof VokabelNode vokabelNode) {
                    view.setDefinitionsText(vokabelNode.getVokabel().getBedeutungenString());
                } else {
                    if (wbTreeCtrl.getSelectedNodeParent() instanceof VokabelNode parentNode) {
                        WbDirection newDir = parentNode.getVokabel().getDirection().getOpposite();
                        String label = wbTreeCtrl.getSelectedNodeLabel();
                        wbManager.getAktWbSession().setDirection(newDir);
                        List<Vokabel> vokabels = wbManager.getAktWbSession().fetchVokabeln(label);
                        wbTreeCtrl.appendVokabelnToSelectedTreeItem(vokabels);
                    }
                }
            }
        }
        finally{
            ignoreChanges = false;
        }
    }

    private TextField getEdWort() {
        if (edWort!=null)
            return edWort;

        edWort = new TextField();
        edWort.setPrefColumnCount(20);
        edWort.setFont(Font.font("Segoe UI", 15));
        edWort.setPromptText("Wort eingeben …");
        edWort.setMaxWidth(Double.MAX_VALUE);
        return edWort;
    }



    private void showDummies() {


        // Beispiel-Daten
        var v1 = new Vokabel("Baum", List.of("Tree", "Arbre"));
        var v2 = new Vokabel("Haus", List.of("House", "Maison"));
        List<String> beds = new ArrayList<>();
        for (int i=0; i<30; i++)
            beds.add("Bed " + i);
        var v3 = new Vokabel("etc", beds);

        wbTreeCtrl.showVokabeln(List.of(v1, v2, v3));
    }

    /**
     * Ersetzt addKeyListener(KeyListener).
     * In JavaFX: Event-Handler auf edWort UND toolbarMain.
     * Alternativ: auf this (BorderPane) → fängt alles auf.
     */
    public void addKeyEventHandler(javafx.event.EventHandler<KeyEvent> handler) {
        edWort.addEventHandler(KeyEvent.KEY_PRESSED, handler);
        view.getToolbarMain().addEventHandler(KeyEvent.KEY_PRESSED, handler);
    }
}
