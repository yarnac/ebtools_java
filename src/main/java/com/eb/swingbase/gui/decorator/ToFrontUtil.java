package com.eb.swingbase.gui.decorator;

import com.eb.swingbase.gui.EbSwingUtils;

import javax.swing.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ToFrontUtil {

    public void ensureFrameIsActive(JFrame frame) {

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                activate(frame);
            }
        });

        frame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                activate(frame);
            }
        });
    }

    public void activate(JFrame frame) {

        SwingUtilities.invokeLater(() -> {

            if (!frame.isDisplayable() || !frame.isVisible()) {
                return;
            }

            frame.setAlwaysOnTop(true);
            frame.toFront();
            frame.requestFocus();

            //frame.setAlwaysOnTop(false);
        });
    }


    public void ensureFrameIsAvtive(JFrame frame)
    {
        toFromtUsingWindowListener(frame);
        toFrontUsingComponentListener(frame);

        EbSwingUtils.invokeLader(3400, ()-> {
            frame.setAlwaysOnTop(false);
            // frame.toFront();
            frame.requestFocus();
        });


    }


    private void toFromtUsingWindowListener(JFrame frame) {
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                super.windowOpened(e);
                frame.toFront();
                frame.requestFocus();
                frame.setAlwaysOnTop(true);
                //EbSwingUtils.invokeLader(200, ()->frame.setAlwaysOnTop(false));
            }
        });
    }

    private void toFrontUsingComponentListener(JFrame frame) {
        frame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        frame.toFront();
                        frame.requestFocus();
                        frame.setAlwaysOnTop(true);
                        //frame.setAlwaysOnTop(false);
                    }
                });
            }
        });
    }

}
