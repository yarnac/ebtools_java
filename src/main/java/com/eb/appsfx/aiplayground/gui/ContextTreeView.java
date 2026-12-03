package com.eb.appsfx.aiplayground.gui;

import javafx.scene.control.TreeView;
import lombok.Getter;

@Getter
public class ContextTreeView {
    private final TreeView<ContextTreeItem> view;

    public ContextTreeView() {
        view = new TreeView<ContextTreeItem>();
    }


}
