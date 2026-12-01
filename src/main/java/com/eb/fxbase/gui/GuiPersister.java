package com.eb.fxbase.gui;

import com.eb.base.extensions.JsonExtensions;
import com.eb.base.inifile.api.IniFile;
import javafx.application.Platform;
import javafx.scene.control.ComboBox;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputControl;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.ArrayList;
import java.util.List;

public class GuiPersister {

    private final IniFile iniFile;
    private final String sectionName;
    private final List<Runnable> closeActions = new ArrayList<>();
    private final List<Runnable> openActions = new ArrayList<>() ;

    public GuiPersister(IniFile iniFile, String sectionName, Stage stage) {

        this.iniFile = iniFile;
        this.sectionName = sectionName;
        registerOpenCloseEvents(stage);
    }

    public void registerControl(String name, ComboBox cb){
        int index = iniFile.getSectionValueAsInteger(sectionName, name + "_Index", -1);
        if (index>=0)
            cb.getSelectionModel().select(index);
        closeActions.add(()->
        {
            iniFile.setSectionValue(sectionName, name + "_Index", "" + cb.getSelectionModel().getSelectedIndex());
        });
    }

    public void registerControl(String name, TextInputControl ed){
        String str  = iniFile.getSectionValue(sectionName, name + "_Text", "");
        ed.setText(JsonExtensions.jsonToString(str));

        closeActions.add(()->
        {
            String outStr = JsonExtensions.jsonFromString(ed.getText());
            iniFile.setSectionValue(sectionName, name + "_Text", outStr);
        });
    }

    public void registerStage(String name, Stage stage1, double width, double height) {
        double realWidth = iniFile.getSectionDouble(sectionName, name + "_Width",  width);
        double realHeight = iniFile.getSectionDouble(sectionName, name + "_Height",  height);
        stage1.setWidth(realWidth);
        stage1.setHeight(realHeight);

        closeActions.add(()->
            {
                iniFile.setSectionValue(sectionName, name + "_Width", stage1.getWidth());
                iniFile.setSectionValue(sectionName, name + "_Height", stage1.getHeight());
            });
    }

    public void registerControl(String mainSplit, SplitPane splitPane) {

        openActions.add(()-> restoreSplitDividerPositions(mainSplit, splitPane));
        closeActions.add(()-> storeSplitDividerPositions(mainSplit, splitPane));
    }

    private void storeSplitDividerPositions(String mainSplit, SplitPane splitPane) {
        if (splitPane.getDividers().isEmpty())
            return;

        double[] saveDividerPosition = splitPane.getDividerPositions();
        iniFile.setSectionValue(sectionName, mainSplit + "_DividerPosition", saveDividerPosition);
    }

    private void restoreSplitDividerPositions(String mainSplit, SplitPane splitPane) {

        if (splitPane.getDividers().isEmpty())
            return;

        List<Double> list = iniFile.getSectionDoubleList(sectionName, mainSplit + "_DividerPosition", -1.0);
        if (!list.isEmpty()) {
            double[] dividers = new double[list.size()];
            for (int i = 0; i < splitPane.getDividers().size(); i++) {
                if (list.size() > i) {
                    dividers[i] = list.get(i);
                }
            }
            splitPane.setDividerPositions(dividers);
        }
    }

    private void registerOpenCloseEvents(Stage stage) {
        stage.addEventHandler(WindowEvent.WINDOW_SHOWN, event -> {
            Platform.runLater(() -> {
                executeActions(openActions);
            });
        });

        stage.addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, event -> {
            executeActions(closeActions);
            try {
                iniFile.Write();
            } catch (Exception e) {
                System.err.println("INI-Datei konnte nicht gespeichert werden: " + e.getMessage());
            }
        });
    }

    private void executeActions(List<Runnable> actions) {
        for (Runnable action : actions) {
            try {
                action.run();
            } catch (Exception e) {
                System.err.println("Fehler beim Laden / Speichern des GUI-Zustands: " + e.getMessage());
            }
        }
        openActions.clear();
    }
}
