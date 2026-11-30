package com.eb.appsfx.aiplayground.gui;

import javafx.application.Platform;

public class AiChatCtrl {

    AiChatUi viewSight;
    private AiRequestController aiRequestController;

    public AiChatCtrl(AiChatUi aiChatUi) {

        viewSight = aiChatUi;
        RequestService service = new RequestServiceImpl() {
        };

        AiRequestController ctrl = new AiRequestController(service, response -> handleAnswer(response));
        setAiRequestController(ctrl);
    }

    private void handleAnswer(AiRequestResponse response) {
        Platform.runLater(() -> {
            setOutputText(response.getResponseText());
        });

    }

    public void setAiRequestController(AiRequestController aiRequestController) {
        this.aiRequestController = aiRequestController;
        // Add listener to the send button
        viewSight.getSendRequestButton().setOnAction(event -> handleSendRequest());
    }

    public void setInputSystemText(String inputText) {
        viewSight.setInputSystemText(inputText);
    }

    public String getInputSystemText() {
        return viewSight.getInputSystemText();
    }

    public void setInputUserText(String inputText) {
        viewSight.setInputUserText(inputText);
    }

    public String getInputUserText() {
        return viewSight.getInputUserText();
    }

    public void setOutputText(String outputText) {
        viewSight.setOutputText(outputText);
    }

    public String getOutputText() {
        return viewSight.getOutputText();
    }

    private void handleSendRequest() {
        if (aiRequestController != null) {
            String systemMsg = getInputSystemText();
            String userMsg = getInputUserText();
            // Using a default model - in a real implementation this could be configurable
            String model = "qwen2.5:3b";

            aiRequestController.processAiRequest(systemMsg, userMsg, model);
        }
    }
}
