package com.eb.fxbase.gui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextInputControl;

public class GuiDecoratorEventsFx {

    public  <T> GuiDecoratorEventsFx addChangedAction(ComboBox<T> cb, Runnable action) {
        cb.valueProperty().addListener((observable, oldValue, newValue) -> action.run());
        return this;
    }

    public GuiDecoratorEventsFx addChangedAction(TextInputControl textField, Runnable action) {
        textField.textProperty().addListener((obs, old, val) -> action.run());
        return this;
    }
}
