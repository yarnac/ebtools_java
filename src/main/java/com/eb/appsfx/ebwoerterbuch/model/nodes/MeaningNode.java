package com.eb.appsfx.ebwoerterbuch.model.nodes;

import java.util.List;

public class MeaningNode
        extends WbTreeNode {

    private String text;
    private WbTreeNode parent;

    public MeaningNode(String bed, WbTreeNode parentNode) {
        text = bed;
        this.parent = parentNode;
    }

    @Override
    public boolean isMeaning()
    {
        return true;
    }

    @Override
    public String label() {
        return text;
    }

    @Override
    public boolean isLeaf() {
        return true;
    }

    @Override
    public List<WbTreeNode> getChildren() {
        return List.of();
    }


}
