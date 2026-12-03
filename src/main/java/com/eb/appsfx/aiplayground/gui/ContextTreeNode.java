package com.eb.appsfx.aiplayground.gui;

import com.eb.model.aichat.domain.context.Context;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContextTreeNode {
    private String name;
    private String path;
    private Context context;

    public ContextTreeNode(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    public ContextTreeNode(Context context) {
        this.name = context.getName();
        this.context = context;
    }
}
