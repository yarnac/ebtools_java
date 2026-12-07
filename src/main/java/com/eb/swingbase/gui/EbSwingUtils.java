package com.eb.swingbase.gui;


import javax.swing.*;

public class EbSwingUtils {

    public static void invokeLader(int milliseconds, Runnable action) {
        Timer timer = new Timer(milliseconds, e -> {
            action.run();
            ((Timer)e.getSource()).stop();
        });
        timer.setRepeats(false);
        timer.start();
    }
}
