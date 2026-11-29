package com.eb.appsfx.ebwoerterbuch.model.nodes;

import java.util.List;

/**
 * Reines Datenmodell für den Vokabelbaum.
 * Keine Abhängigkeit von javafx.*
 *
 *   VokabelNode   →  Zweig (hat Bedeutungen)
 *   MeaningNode   →  Blatt  (ein Begriffs-Text)
 */
public abstract class WbTreeNode  {
    
    public abstract boolean isMeaning();

    /** Der anzeigbare Text (Wort bzw. Bedeutung). */
    public abstract String label();

    /** Ob dieser Knoten Kinder hat. */
    public boolean isLeaf() { return false; }

    @Override
    public String toString()
    {
        return getClass().getSimpleName() + ": " + label();
    }

    public abstract List<WbTreeNode> getChildren();
}
