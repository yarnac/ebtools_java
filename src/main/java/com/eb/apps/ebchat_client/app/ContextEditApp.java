/*
 * Copyright parcIT GmbH
 *
 * Dieser Source-Code steht unter dem alleinigen Urheberschutz der parcIT GmbH.
 * Die Nutzung und Weitergabe ist nur mit ausdrücklicher Erlaubnis der parcIT GmbH gestattet.
 *
 */

package com.eb.apps.ebchat_client.app;
import com.eb.apps.ebchat_client.gui.edcontext.app.ContextEditDlg;

import javax.swing.*;


public class ContextEditApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(ContextEditDlg::Show);

    }
}
