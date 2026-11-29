package com.eb.fxbase.gui;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.MenuBar;

import java.util.ArrayList;
import java.util.List;

/**
 * JavaFX-Ersatz für GuiDecorator.
 *
 * Verwaltet:
 *   – Toolbar-Registry (nach Name)
 *   – Menubars
 *   – Close-Aktionen
 *   – Tastatur- / Maus-Event-Registry
 *
 * In späteren Iterationen: IniFile-Anbindung, GuiPersisterFx.
 */
public class GuiDecoratorFx {

    private final GuiDecoratorToolBarsFx toolBars;
    private MenuBar menuBar;
    private final List<Runnable> closeActions = new ArrayList<>();

    public GuiDecoratorFx() {
        toolBars = new GuiDecoratorToolBarsFx();
    }

    public GuiDecoratorToolBarsFx toolBars() { return toolBars; }

    public MenuBar getMenuBar()              { return menuBar; }
    public void    setMenuBar(MenuBar bar)   { this.menuBar = bar; }

    // ── Close-Aktionen (ersetzt WindowAdapter.windowClosing) ──
    public void addCloseAction(Runnable action) {
        closeActions.add(action);
    }

    public void runCloseActions() {
        for (Runnable r : closeActions)
            r.run();
    }

    // ── Tastatur (ersetzt addKeyPressAction mit InputMap/ActionMap) ──
    public void addKeyPressAction(Node target, javafx.event.EventType<javafx.scene.input.KeyEvent> type,
                                  javafx.scene.input.KeyCode key, Runnable action) {
        target.addEventHandler(type, e -> {
            if (e.getCode() == key)
                Platform.runLater(action);
        });
    }

    // ── Doppelklick (ersetzt addMouseDoubleClickAction) ──
    public void addMouseDoubleClickAction(Node target, Runnable action) {
        target.addEventHandler(javafx.scene.input.MouseEvent.MOUSE_CLICKED, e -> {
            if (e.getClickCount() == 2)
                Platform.runLater(action);
        });
    }

    // ── Enter / Return (ersetzt addOnEnterOrReturnPressed) ──
    public void addOnEnterPressed(Node target, Runnable action) {
        target.addEventHandler(javafx.scene.input.KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == javafx.scene.input.KeyCode.ENTER)
                Platform.runLater(action);
        });
    }

    public GuiDecoratorEventsFx events() {
        return new GuiDecoratorEventsFx();
    }
}
