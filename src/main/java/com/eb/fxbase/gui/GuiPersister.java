package com.eb.fxbase.gui;

import com.eb.base.inifile.api.IniFile;
import javafx.scene.control.ComboBox;
import javafx.scene.control.SplitPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.ArrayList;
import java.util.List;

public class GuiPersister {

    private final IniFile iniFile;
    private final String sectionName;
    private final List<Runnable> closeActions ;

    public GuiPersister(IniFile iniFile, String sectionName, Stage stage) {

        this.iniFile = iniFile;
        this.sectionName = sectionName;
        closeActions = new ArrayList<>();
        stage.setOnCloseRequest(this::handleStageClosed);

    }

    private void handleStageClosed(WindowEvent windowEvent) {
        for(Runnable closeAction : closeActions){
            try {
                closeAction.run();
            } catch (Exception e) {
                // Loggen, aber nicht blockieren
                System.err.println("Fehler beim Speichern des GUI-Zustands: " + e.getMessage());
            }
        }
        try {
            iniFile.Write();
        } catch (Exception e) {
            System.err.println("INI-Datei konnte nicht gespeichert werden: " + e.getMessage());
        }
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

        List<Double> list = iniFile.getSectionDoubleList(sectionName, mainSplit + "_DividerPosition", -1.0);
        if (!list.isEmpty()){
            double[] dividers = new double[list.size()];
            for (int i = 0; i < splitPane.getDividers().size(); i++) {
                if (list.size() > i) {
                    dividers[i] = list.get(i);
                }
            }
            splitPane.setDividerPositions(dividers);
        }



        closeActions.add(() -> {
            if (!splitPane.getDividers().isEmpty()) {

                double[] saveDividerPosition = splitPane.getDividerPositions();
                iniFile.setSectionValue(sectionName, mainSplit + "_DividerPosition", saveDividerPosition);
            }
        });
    }
}
