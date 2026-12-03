package com.eb.appsfx.aiplayground.gui;

import com.eb.model.aichat.domain.context.Context;
import javafx.scene.control.TreeItem;
import lombok.Getter;

@Getter
public class ContextTreeItem extends TreeItem<ContextTreeNode> {

    public ContextTreeItem(String name) {
        setValue(new ContextTreeNode(name));
    }

    public ContextTreeItem(Context context) {
        setValue(new ContextTreeNode(context));
    }

    @Override
    public String toString() {
        return getValue().getName();
    }
}
