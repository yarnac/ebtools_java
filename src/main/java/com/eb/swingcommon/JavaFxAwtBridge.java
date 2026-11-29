package com.eb.swingcommon;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import static java.lang.System.out;

/* Systemabstraktion für awt Klassen, die nicht in der Swing GUI verwendet werden. */
public class JavaFxAwtBridge {
    public static void open(String fileName) {
        try {
            Desktop.getDesktop().open(new File(fileName));
        }
        catch (IOException e) {
            out.println(e.getLocalizedMessage());
        }
    }

    public static void showWebseite(String address) {
        try {
            Desktop.getDesktop().browse(new URI(address.replace(" ", "+")));
        }
        catch (IOException e) {
            out.println(e.getLocalizedMessage());
        }
        catch (URISyntaxException e) {

            out.println(e.getLocalizedMessage());
        }
    }
}
