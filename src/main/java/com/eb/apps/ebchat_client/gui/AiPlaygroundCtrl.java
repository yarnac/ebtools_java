package com.eb.apps.ebchat_client.gui;

import com.eb.apps.ebchat_client.gui.edcontext.gui.ContextEditorPanelCtrl;
import com.eb.apps.ebchat_client.gui.edrequest.EdRequestCtrl;
import com.eb.base.GlobaleEinstellungen;
import com.eb.apps.ebchat_client.gui.edcontext.app.ContextEditDlg;
import com.eb.base.ai_service.llm_client.api.*;
import com.eb.base.ai_service.llm_client.infrastructure.contentmapping.JsonFileAppendUtil;
import com.eb.base.ai_service.llmreqstore.LlmRequestManager;
import com.eb.swingbase.gui.decorator.GuiDecorator;
import com.eb.swingbase.gui.IC;
import com.eb.swingbase.gui.ICF;
import com.eb.swingbase.gui.decorator.GuiDecoratorToolBars;
import com.eb.swingbase.gui.persist.ComponentPersisterFactory;
import com.eb.swingbase.gui.persist.IComponentPersister;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;
import com.eb.model.aichat.domain.chat.AiChatManager;
import com.eb.base.io.FileUtil;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AiPlaygroundCtrl {

    private final LlmRequestManager llmRequestManager;
    private final AiInputOutputPanelCtrl aiInputOutputPanelCtrl;
    private final AiInputOutputPanel aiInputOutputPanel;
    private final ContextEditorPanelCtrl contextEditorPanelCtrl;
    private final IniFile myIniFile;
    AiPlaygroundWindow window;
    private GuiDecorator decorator;

    private static final ExecutorService executor = Executors.newFixedThreadPool(4);
    private JComboBox<LlmRequest> cbRequests;
    private AiChatManager chatManager;


    public AiPlaygroundCtrl() {
        setMyIcon();

        myIniFile = IniFileProvider.createIniFile("JavaAiPlaygroundCtrl.ini");
        JsonFileAppendUtil.addAllowedDirectories(myIniFile.getSectionValues("AllowedPaths"));
        chatManager = AiChatManager.getCurrent();
        llmRequestManager = LlmRequestManager.current();



        window = new AiPlaygroundWindow();
        aiInputOutputPanel = window.getAiInputOutputPanel();

        contextEditorPanelCtrl = new ContextEditorPanelCtrl(window.getContextEditorPanel());
        aiInputOutputPanelCtrl = new AiInputOutputPanelCtrl(aiInputOutputPanel, window);

        decorator = new GuiDecorator(window, myIniFile,"Einstellungen");

        decorate();
        registerPersister(myIniFile);


        contextEditorPanelCtrl.setPromptConsumer((String s)-> window.setInput(s));
        contextEditorPanelCtrl.setPromptOutputConsumer((String s)-> window.setInput(s));

        SwingUtilities.invokeLater(() -> {window.setVisible(true);});

        // ✅ Empfehlung der AI qwen3.5:9
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            decorator.executeCloseActionsIfNeeded();
            executor.shutdown();
        }));

    }

    private void registerPersister(IniFile iniFile) {
        IComponentPersister persister = ComponentPersisterFactory.createCryptedIniFilePersister(iniFile);

        aiInputOutputPanelCtrl.registerPersister(persister);


        persister.addComponentItem(window.getSplitPanelMain().getSplitPane(), "SplitPanelMain");
        SwingUtilities.invokeLater(() -> persister.loadAndSetComponentItems());
        decorator.addCloseAction(persister::persistComponentItems);
    }

    private void decorate() {

        decorateMainToolbar();
        decorateMenuBar();
    }

    private void setMyIcon() {
        try {
            if (!GlobaleEinstellungen.isWindows()) {
                System.out.println(UIManager.getLookAndFeel());
                System.out.println(UIManager.getLookAndFeel().getClass().getName());
                UIManager.setLookAndFeel(
                        UIManager.getCrossPlatformLookAndFeelClassName()
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void decorateMainToolbar() {
        GuiDecoratorToolBars toolBarDecorator = decorator.toolBars();

        toolBarDecorator.setCurrentContainer("MainToolbar");

        decorator.addEditIniFileButton(chatManager.getLlmModelProvider().getModelFileName());

        toolBarDecorator.addToolbarButton("Speichern Main", IC.SAVE_ADD, (x)->{});
        toolBarDecorator.addToolbarButton("Edit Requests", ICF.Flowchart, this::openRequestEditor);
        toolBarDecorator.addToolbarButton("Edit Contexts", ICF.Code, (x)->{SwingUtilities.invokeLater(ContextEditDlg::Show);});
        toolBarDecorator.addToolbarButton("Open DataFiles", ICF.History_Edit, (x)-> {
            FileUtil.open(chatManager.getLlmModelProvider().getModelFileName());
        });
    }

    private void openRequestEditor(ActionEvent actionEvent) {
        EdRequestCtrl edRequestCtrl = new EdRequestCtrl();
        edRequestCtrl.onExportRequest(this::handleSetRequest);
    }

    private void decorateMenuBar() {
        decorator.menuBars().setCurrentMenu("Datei");
        decorator.menuBars().addMenuItem("Abfrage neu starten",()->aiInputOutputPanelCtrl.sendRequest(false), KeyEvent.VK_F5, 0);
        decorator.menuBars().addMenuItem("Abfrage fortsetzen",()->aiInputOutputPanelCtrl.sendRequest(true), KeyEvent.VK_F4,0);
        JCheckBoxMenuItem chkBoxProtokoll = decorator.menuBars().addJCheckBoxMenuItem("Abfragen protokollieren", () -> {
        }, 0, 0);
        decorator.menuBars().addMenuItem("Speichern",()->aiInputOutputPanelCtrl.speichereRequest(), KeyEvent.VK_S,InputEvent.CTRL_DOWN_MASK);
    }

    private void handleSetRequest(LlmRequest request) {
        LlmRequest.LastLlmMessageInfo info = request.getLastLlmMessageInfo();



        window.setInputPraefixText(info.system.replace("<system>",""));
        window.setInputText(info.user.replace("<user>",""));
        window.setOutputText(info.assistant.replace("<assistant>",""));

        aiInputOutputPanelCtrl.setActRequest(request);
    }
}
