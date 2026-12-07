package com.eb.swingbase.gui.decorator;

import com.eb.swingbase.gui.EbGridBagUtil;
import com.eb.swingbase.gui.EbSwingUtils;
import com.eb.swingbase.gui.IC;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.io.FileUtil;
import lombok.Setter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class GuiDecorator {
	private final IniFile iniFile;
    private JFrame frame;
	private final GuiDecoratorMenuBars menuBars;
	private final GuiDecoratorToolBars toolBars;

	public GuiDecoratorMenuBars menuBars() { return menuBars; }
	public GuiDecoratorToolBars toolBars() { return toolBars; }

	private final List<Runnable> closeActions = new ArrayList<>();

	public GuiDecorator() {
		toolBars = new GuiDecoratorToolBars();
		menuBars = new GuiDecoratorMenuBars(null);
		iniFile = null;
	}

	public GuiDecorator(JFrame frame) {
		toolBars = new GuiDecoratorToolBars(frame);
		menuBars = new GuiDecoratorMenuBars(frame);
		iniFile = null;
	}

	public GuiDecorator(JPanel panel) {
		toolBars = new GuiDecoratorToolBars(panel);
		menuBars = new GuiDecoratorMenuBars(null);
		iniFile = null;
	}

	public GuiDecorator(JFrame frame, IniFile newIniFile, String einstellungen) {
		this.frame = frame;
		iniFile = newIniFile;

		toolBars = new GuiDecoratorToolBars(frame);
		menuBars = new GuiDecoratorMenuBars(frame);

		new ToFrontUtil().ensureFrameIsActive(frame);

		EbSwingUtils.invokeLader(3400, ()-> {
			frame.setAlwaysOnTop(false);
		});


		GuiPersister.registerAndLoadStatus(frame, newIniFile,einstellungen);
		WindowAdapter adapter = new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				executeCloseActions(closeActions);
			}
        };

		try {
			Class<?> applicationClass = Class.forName("com.apple.eawt.Application");
			Object application = applicationClass.getMethod("getApplication").invoke(null);

			Class<?> quitHandlerClass = Class.forName("com.apple.eawt.QuitHandler");
			Object quitHandler = java.lang.reflect.Proxy.newProxyInstance(
					quitHandlerClass.getClassLoader(),
					new Class[]{quitHandlerClass},
					(proxy, method, args) -> {
						if ("handleQuit".equals(method.getName())) {
							executeCloseActions(closeActions);
							System.exit(0);
						}
						return null;
					}
			);

			applicationClass.getMethod("setQuitHandler", quitHandlerClass).invoke(application, quitHandler);

		} catch (Exception e) {
			// Fallback für Nicht-macOS-Systeme
			System.out.println("Kein macOS QuitHandler verfügbar: " + e.getMessage());
		}

		this.frame.addWindowListener(adapter);
	}



	public void addCloseAction(Runnable action) {
		closeActions.add(action);
	}


	private void executeCloseActions(List<Runnable> closeActions) {
		if (closeActions.isEmpty()) {
			return;
		}
		while(!closeActions.isEmpty()) {
            Runnable closeAction = closeActions.get(0);
			closeActions.remove(0);
			closeAction.run();
		}
		if (iniFile != null) {
			iniFile.Write();
		}
	}

	/*
	public void addWatchClipboardButton(String toolBarName, JFrame jFrame, Consumer<Boolean> handleWatchClipboardChanged) {
		addToggleButton(toolBarName,  "Watch Clipboard", IC.CLIPBOARD_DEL, IC.CLIPBOARD_UP, x->switchTopMost(jFrame));
	}
	*/

	public void addEditIniFileButton(String ... fileNames) {

		if (iniFile==null)
			throw new IllegalStateException("Ini file must be set before calling this method");
		if (fileNames==null || fileNames.length==0)
			toolBars().addToolbarButton("Edit Inifile", IC.EDITDOC, x-> openFile(iniFile.getFileName()));
		else
			toolBars().addToolbarButton("Edit Inifile", IC.EDITDOC, x-> openFiles(fileNames));

	}

	private void openFiles(String[] fileNames) {
		for (String fileName : fileNames) {
			openFile(fileName);
		}
		if (Arrays.stream(fileNames).noneMatch(fileName -> fileName.equals(iniFile.getFileName()))) {
			openFile(iniFile.getFileName());
		}
	}

	private void openFile(String fileName) {
		FileUtil.open(fileName);
	}

	public Image getImage(IC ic) {
		return ic.getCachedImage();
	}

	public Image getImage(IC ic, int size) {
		return ic.getImage(size);
	}

	public void addMouseDoubleClickAction(JComponent list, Runnable action) {
		list.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					action.run();
				}
			}
		});
	}

	public void addKeyPressAction(JComponent list, String key, Runnable action) {
		InputMap inputMap = list.getInputMap(JComponent.WHEN_FOCUSED);
		ActionMap actionMap = list.getActionMap();
		String upperCaseKey = key.toUpperCase();
		String actionMapKey = "pressed" + upperCaseKey;

		// Taste registrieren
		inputMap.put(KeyStroke.getKeyStroke(upperCaseKey), actionMapKey);


		actionMap.put(actionMapKey, new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				action.run();
			}
		});
	}

	public void addOnEnterOrReturnPressed(JComponent component, Runnable runnable) {
		component.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					System.out.println("Return oder Enter wurde gedrückt!");
					runnable.run();
				}
			}
		});
	}

    public void executeCloseActionsIfNeeded() {
		executeCloseActions(closeActions);

    }

    static class ReturnEnterKeyListener extends KeyAdapter {
		@Override
		public void keyPressed(KeyEvent e) {
			if (e.getKeyCode() == KeyEvent.VK_ENTER) {
				System.out.println("Return oder Enter wurde gedrückt!");
			}
		}
	}

	public void setFrame(JFrame frame) {
		this.frame = frame;
		toolBars().setFrame(frame);
		menuBars().setFrame(frame);
	}
}