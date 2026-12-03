package com.eb.appsfx.aiplayground.gui;
/*
 * Copyright parcIT GmbH
 *
 * Dieser Source-Code steht unter dem alleinigen Urheberschutz der parcIT GmbH.
 * Die Nutzung und Weitergabe ist nur mit ausdrücklicher Erlaubnis der parcIT GmbH gestattet.
 *
 */

import com.eb.model.aichat.domain.context.Context;
import com.eb.model.aichat.domain.context.ContextWithFiles;

import javafx.scene.control.TreeItem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContextTreeBuilderFx {

    public static ContextTreeItem createTreeModel(List<ContextWithFiles> contexts) {
        ContextTreeItem rootNode = new ContextTreeItem("Kontexte");

        /*
         * Speichert bereits erzeugte Verzeichnisknoten.
         *
         * Schlüssel beispielsweise:
         *   Entwicklung
         *   Entwicklung/Java
         *   Entwicklung/C#
         */
        Map<String, ContextTreeItem> folderNodes = new HashMap<>();


        for (ContextWithFiles context : contexts) {
            ContextTreeItem parentNode =
                    getOrCreateFolderNode(rootNode, folderNodes, context.getKnoten());

            String path = parentNode.getValue().getPath();
            ContextTreeItem contextNode = new ContextTreeItem(context);
            contextNode.getValue().setPath(path);

            parentNode.getChildren().add(contextNode);
        }

        return rootNode;
    }

    private static ContextTreeItem getOrCreateFolderNode(
            ContextTreeItem rootItem,
            Map<String, ContextTreeItem> folderNodes,
            String knotenPath) {

        if (knotenPath == null || knotenPath.isBlank()) {
            return rootItem;
        }

        ContextTreeItem currentItem = rootItem;
        StringBuilder fullPath = new StringBuilder();

        // Leerzeichen um "/" herum sind erlaubt.
        String[] parts = knotenPath.trim().split("\\s*/\\s*");

        for (String part : parts) {
            if (part.isBlank()) {
                continue;
            }

            if (!fullPath.isEmpty()) {
                fullPath.append('/');
            }

            fullPath.append(part);

            String pathKey = fullPath.toString();

            ContextTreeItem folderItem = folderNodes.get(pathKey);

            if (folderItem == null) {
                folderItem = new ContextTreeItem(part);
                folderItem.getValue().setPath(fullPath.toString());
                folderNodes.put(pathKey, folderItem);
                currentItem.getChildren().add(folderItem);
            }

            currentItem = folderItem;
        }

        return currentItem;
    }
}