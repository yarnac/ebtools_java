package com.eb.model.woerterbuch.tobj;

import com.eb.model.woerterbuch.domain.Vokabel;
import com.eb.model.woerterbuch.tobj.nodes.MeaningNode;
import com.eb.model.woerterbuch.tobj.nodes.WbTreeNode;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class VokabelNode extends WbTreeNode {

    @Override
    public boolean isMeaning()
    {
        return false;
    }

    private Vokabel vokabel;
    private final ObservableList<WbTreeNode> meanings = FXCollections.observableArrayList();

    public VokabelNode(Vokabel vokabel) {
        this.vokabel = vokabel;
        vokabel.getBedeutungen().stream()
                .map(bedeutung -> (WbTreeNode) new MeaningNode(bedeutung, this))
                .forEach(meanings::add);
    }

    @Override
    public String label() {
        return vokabel.getWort();
    }

    @Override
    public boolean isLeaf() {
        return meanings.isEmpty();
    }

    @Override
    public List<WbTreeNode> getChildren() {
        return getMeanings();
    }
}
