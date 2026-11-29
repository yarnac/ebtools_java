package com.eb.model.woerterbuch.tobj.nodes;

import com.eb.model.woerterbuch.domain.Vokabel;
import com.eb.model.woerterbuch.tobj.VokabelNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WbTreeBuilder {

    private final HashSet<Vokabel> seen = new HashSet<>();

    public List<WbTreeNode> build(List<Vokabel> vokabeln) {
        seen.clear();
        List<WbTreeNode> nodes = new ArrayList<>();
        for(Vokabel v : vokabeln)
        {
            nodes.add(new VokabelNode(v));
        }
        return nodes;
    }

    /**
     * Ersetzt appendVokabelToNode + expandAll.
     * Reine Datenoperation, keine View-Mutation.
     */
    public List<VokabelNode> append(VokabelNode target,
                                    List<Vokabel> moreVokabeln) {
        List<VokabelNode> added = new ArrayList<>();
        for (Vokabel v : moreVokabeln) {
            if (seen.add(v)) {
                VokabelNode node = new VokabelNode(v);
                // target.getMeanings().add(node);   // ← falls meanings mutable
                added.add(node);
            }
        }
        return added;
    }

    public HashSet<Vokabel> seen() { return seen; }
}
