package com.eb.apps.ebchat_client.gui.edrequest;

import com.eb.base.ai_service.llm_client.api.LlmMessage;
import com.eb.base.ai_service.llm_client.api.LlmRequest;
import com.eb.base.ai_service.llmreqstore.LlmRequestManager;
import com.eb.swingbase.gui.decorator.GuiDecorator;
import com.eb.swingbase.gui.ICF;
import com.eb.swingbase.gui.persist.ComponentPersisterFactory;
import com.eb.swingbase.gui.persist.IComponentPersister;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.inifile.api.IniFileProvider;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;

import java.awt.event.ActionEvent;
import java.util.List;
import java.util.function.Consumer;

public class EdRequestCtrl {

    private final IniFile myIniFile;
    private LlmRequestManager manager;
    private LlmRequest actRequest;
    private EdRequestWindow window;
    private Consumer<LlmRequest> externalLlmRequestConsumer;

    private Runnable updateAction = this::requery;

    public EdRequestCtrl() {



        window = new EdRequestWindow();


        myIniFile = IniFileProvider.createIniFile("EdRequests.ini");
        GuiDecorator decorator = new GuiDecorator(window, myIniFile, "Einstellungen");



        decorator.toolBars().addContainer("tbRequests", window.getRequestsToolBar());
        decorator.toolBars().addToolbarButton("Aktualisiere Request", ICF.RefreshPage, this::requery);
        decorator.toolBars().addToolbarButton("Export Request", ICF.ExportOverlay, this::exportLlmRequest);
        decorator.toolBars().addToolbarButton("Delete Request", ICF.DeleteRed, this::deleteRequestClicked);
        decorator.toolBars().addToolbarButton("Speichern", ICF.Save, (e)->saveSelectedRequest());

        decorator.toolBars().addContainer("tbMessages", window.getMessagesToolBar());
        decorator.toolBars().addToolbarButton("Export Request", ICF.ExportOverlay, this::exportLlmRequestUpToMessage);
        decorator.toolBars().addToolbarButton("Delete Message", ICF.DeleteRed, this::deleteMessageClicked);

        IComponentPersister persister = ComponentPersisterFactory.createIniFilePersister(myIniFile);
        persister.addComponentItem(window.getSplitPane(),"SplitMain");
        persister.loadAndSetComponentItems();
        decorator.addCloseAction(persister::persistComponentItems);

        SwingUtilities.invokeLater(() -> {
            window.setVisible(true);
        });

        manager = LlmRequestManager.current();
        manager.getUpdateActions().add(updateAction);
        decorator.addCloseAction(()->manager.getUpdateActions().remove(updateAction));
        requery();

        window.getEditPanel().getLstRequests().addListSelectionListener(x->handleSelectedRequest(x));
        window.getEditPanel().getLstMessages().addListSelectionListener(x->handleSelectedMessage(x));

        if (!manager.getLlmRequests().isEmpty())
            setSelectedRequest(manager.getLlmRequests().getFirst());
    }

    private void saveSelectedRequest() {
        if (actRequest != null) {
            actRequest.setContentMemo(window.getContentMemo());
            manager.store(actRequest);
            requery();
        }
    }

    private void requery(ActionEvent actionEvent) {
        requery();
    }

    private void requery() {
        window.setRequests(manager.getLlmRequests());
    }

    private void exportLlmRequestUpToMessage(ActionEvent actionEvent) {
        List<LlmMessage> actMessages = window.getEditPanel().getLstMessages().getSelectedValuesList();
        if (actMessages.size() != 1)
            return;
        LlmMessage message = actMessages.get(0);
        int index = actRequest.getMessages().indexOf(message);
        LlmRequest request = actRequest.createCopy();
        for (int i = index + 1; i < actRequest.getMessages().size(); i++) {
            request.getMessages().remove(index + 1);
        }

        request.setRequestId(null);

        if (externalLlmRequestConsumer != null && request != null) {
            externalLlmRequestConsumer.accept(request);
        }

    }

    private void exportLlmRequest(ActionEvent actionEvent) {
        if (externalLlmRequestConsumer != null && actRequest != null) {
            externalLlmRequestConsumer.accept(actRequest);
        }
    }

    private void handleSelectedMessage(ListSelectionEvent x) {

        List<LlmMessage> actMessages = window.getEditPanel().getLstMessages().getSelectedValuesList();
        StringBuilder sb = new StringBuilder();
        for(LlmMessage msg : actMessages) {
            sb.append(msg.getMessageString()).append("\n");
        }
        window.setMessageText(sb.toString());

    }

    private void handleSelectedRequest(ListSelectionEvent x) {
        actRequest = window.getEditPanel().getLstRequests().getSelectedValue();
        if (actRequest != null) {
            setSelectedRequest(actRequest);

        }
    }

    private void setSelectedRequest(LlmRequest request) {
        window.getEditPanel().getLstRequests().setSelectedValue(request, true);

        actRequest = request;
        window.setContentMemo(actRequest.getContentMemo());
        window.setModel(actRequest.getModel());

        window.setMessages(actRequest.getMessages());
        window.setSelectedMessage(actRequest.getMessages().getFirst());
    }

    private void deleteRequestClicked(ActionEvent actionEvent) {
        for(LlmRequest r : window.getEditPanel().getLstRequests().getSelectedValuesList()) {
            manager.deleteRequest(r);
            DefaultListModel<LlmRequest> model = (DefaultListModel<LlmRequest>) window.getEditPanel().getLstRequests().getModel();
            model.removeElement(r);
        }

    }


    private void deleteMessageClicked(ActionEvent actionEvent) {
        List<LlmMessage> actMessages = window.getEditPanel().getLstMessages().getSelectedValuesList();
        if (actMessages.isEmpty()) {
            return;
        }
        for (LlmMessage msg : actMessages) {

            actRequest.getMessages().remove(msg);
            //editPanel.getLstMessages().setModel(model);
        }
        window.setMessages(actRequest.getMessages());
        manager.store(actRequest);

    }

    public static void main(String[] args) {
        EdRequestCtrl ctrl = new EdRequestCtrl();
    }

    public void onExportRequest(Consumer<LlmRequest> consumer) {

        externalLlmRequestConsumer = consumer;

    }
}
