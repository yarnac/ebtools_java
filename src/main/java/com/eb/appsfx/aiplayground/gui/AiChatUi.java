package com.eb.appsfx.aiplayground.gui;

import javafx.geometry.Orientation;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AiChatUi {
    private ToolBar toolbarInputSystem;
    private TextArea edInputSystem;
    private ToolBar toolbarInputUser;
    private TextArea edInputUser;
    private ToolBar toolbarOutput;
    private TextArea edOutput;
    private SplitPane splitPaneInOut;
    private Button sendRequestButton;

    public AiChatUi() {
        initializeView();
    }

    private void initializeView() {
        // Create panels with toolbars for each text area
        toolbarInputSystem = new ToolBar();
        edInputSystem = new TextArea();
        BorderPane inputSystemPanel = createPanelWithToolbar("Input System", toolbarInputSystem, edInputSystem);


        toolbarInputUser = new ToolBar();
        edInputUser = new TextArea();
        BorderPane inputUserPanel = createPanelWithToolbar("Input User", toolbarInputUser, edInputUser);

        toolbarOutput = new ToolBar();
        edOutput = new TextArea();
        BorderPane outputPanel = createPanelWithToolbar("Output", toolbarOutput, edOutput);

        splitPaneInOut = new SplitPane(inputSystemPanel, inputUserPanel, outputPanel);
        splitPaneInOut.setOrientation(Orientation.VERTICAL);

        sendRequestButton = new Button("Send Request");
        toolbarOutput.getItems().add(sendRequestButton);
    }

    private BorderPane createPanelWithToolbar(String title, ToolBar toolbar, TextArea edit) {
        BorderPane panel = new BorderPane();

        Label titleLabel = new Label(title);
        toolbar.getItems().add(titleLabel);

        panel.setTop(toolbar);
        panel.setCenter(edit);

        return panel;
    }

    public void setInputSystemText(String inputText) {
        edInputSystem.setText(inputText);
    }

    public String getInputSystemText() {
        return edInputSystem.getText();
    }

    public void setInputUserText(String inputText) {
        edInputUser.setText(inputText);
    }

    public String getInputUserText() {
        return edInputUser.getText();
    }

    public void setOutputText(String outputText) {
        edOutput.setText(outputText);
    }

    public String getOutputText() {
        return edOutput.getText();
    }
}