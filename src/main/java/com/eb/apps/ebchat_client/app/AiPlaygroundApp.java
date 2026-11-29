package com.eb.apps.ebchat_client.app;

import com.eb.apps.ebchat_client.gui.AiPlaygroundCtrl;
import com.eb.model.aichat.domain.chat.AiChatManager;

import javax.swing.*;

public class AiPlaygroundApp {

    public static void main(String[] args) {

        AiChatManager.getCurrent();

        SwingUtilities.invokeLater(() -> {
            AiPlaygroundCtrl ctrl = new AiPlaygroundCtrl();
        });
    }
}
