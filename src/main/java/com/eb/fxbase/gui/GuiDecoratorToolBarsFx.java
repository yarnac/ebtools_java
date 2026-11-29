package com.eb.fxbase.gui;

import com.eb.base.io.FileUtil;
import javafx.application.Platform;
import javafx.geometry.Orientation;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * JavaFX-Ersatz für GuiDecoratorToolBars.
 *
 * Registry:  Name → ToolBar
 * Factory:   addToolbarButton, addToggleButton, addToolbarComboBox, …
 */
public class GuiDecoratorToolBarsFx {

    private final Map<String, ToolBar> registry = new HashMap<>();
    private ToolBar current;

    // ── Registry ──
    public GuiDecoratorToolBarsFx registerContainer(String name, ToolBar bar) {
        registry.put(name, bar);
        current = bar;
        return this;
    }

    public void setCurrentContainer(String name) {
        current = registry.get(name);
    }

    public ToolBar getContainer(String name) {
        return registry.get(name);
    }

    private void checkCurrent() {
        if (current == null)
            throw new IllegalStateException(
                    "GuiDecoratorToolBarsFx: Kein Container aktiv. "
                            + "setCurrentContainer() aufrufen.");
    }

    public GuiDecoratorToolBarsFx addToolbarButton(String tooltip, IC icon, Runnable action) {

        createToolbarButton(tooltip, icon, action);
        return this;
    }

    public Button createToolbarButton(String tooltip, IC icon, Runnable action)
    {
        checkCurrent();
        Button btn = new Button();
        btn.setGraphic(new ImageView(icon.getFxImage()));
        btn.setTooltip(new Tooltip(tooltip));
        btn.setOnAction(e -> Platform.runLater(action));
        current.getItems().add(btn);
        return btn;
    }

    public GuiDecoratorToolBarsFx addToggleButton(String tooltip, IC iconOff, IC iconOn,
                                        Consumer<Boolean> onToggled)
    {
        createToggleButton(tooltip, iconOff, iconOn, onToggled);
        return this;
    }

    // ── ToggleButton mit zwei Icons ──
    public ToggleButton createToggleButton(String tooltip, IC iconOff, IC iconOn,
                                        Consumer<Boolean> onToggled) {
        checkCurrent();
        ToggleButton btn = new ToggleButton();
        btn.setTooltip(new Tooltip(tooltip));

        ImageView imgOff = new ImageView(iconOff.getFxImage());
        ImageView imgOn  = new ImageView(iconOn.getFxImage());
        btn.setGraphic(imgOff);

        btn.selectedProperty().addListener((obs, was, is) ->
                btn.setGraphic(is ? imgOn : imgOff));

        btn.setOnAction(e -> Platform.runLater(() ->
                onToggled.accept(btn.isSelected())));

        current.getItems().add(btn);
        return btn;
    }

    // ── ComboBox ──
    public <T> ComboBox<T> addToolbarComboBox(String tooltip,
                                              List<T> items,
                                              double preferedSize,
                                              Consumer<T> onSelected) {
        checkCurrent();
        ComboBox<T> cb = new ComboBox<>();
        cb.getItems().setAll(items);
        cb.setTooltip(new Tooltip(tooltip));
        cb.setPrefWidth(preferedSize);

        cb.valueProperty().addListener((obs, old, val) -> {
            if (val != null)
                Platform.runLater(() -> onSelected.accept(val));
        });

        current.getItems().add(cb);
        return cb;
    }

    // ── ProgressBar ──
    public ProgressBar addToolbarProgressBar(String tooltip) {
        checkCurrent();
        ProgressBar pb = new ProgressBar();
        pb.setTooltip(new Tooltip(tooltip));
        current.getItems().add(pb);
        return pb;
    }

    // ── Separator ──
    public void addToolbarSeparator() {
        checkCurrent();
        Separator sep = new Separator(Orientation.VERTICAL);
        sep.setMinWidth(4);
        sep.setMaxWidth(4);
        current.getItems().add(sep);
    }

    // ── TopMost-Button (Stage-bezogen) ──
    public void addTopMostButton(Stage stage) {
        addToggleButton("TopMost", IC.PIN_ORANGE, IC.PIN_RED,
                x -> stage.setAlwaysOnTop(x));
    }

    public <T extends Control> T addToolbarControl(String tooltip, T control, double width) {
        checkCurrent();
        control.setPrefWidth(width);
        control.setTooltip(new Tooltip(tooltip));
        control.setPrefWidth(width);
        current.getItems().add(control);
        return control;
    }

    public void addTopMostToggleButton(Stage stage) {
        createToggleButton("Topmost", IC.PIN_ORANGE, IC.PIN_RED, (onTop)->{
            stage.setAlwaysOnTop(onTop);
            if (onTop)
            {
                stage.toFront();
            }

        });

    }

    public void addOpenFileNamesToolbarButton(String title, String ... fileNames) {
        addToolbarButton(title, IC.EDITDOC, () -> {
           for (String fileName : fileNames) {
               FileUtil.open(fileName);
           }
        });

    }
}
