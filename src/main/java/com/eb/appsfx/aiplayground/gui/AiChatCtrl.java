package com.eb.appsfx.aiplayground.gui;

import com.eb.appsfx.aiplayground.app.AiCodeGeneratorViewCtrl;
import com.eb.appsfx.aiplayground.infrastructure.AiRequestController;
import com.eb.appsfx.aiplayground.infrastructure.AiRequestResponse;
import com.eb.appsfx.aiplayground.infrastructure.RequestService;
import com.eb.appsfx.aiplayground.infrastructure.RequestServiceImpl;
import com.eb.base.ai_service.codegen.AiCodeGeneratorFrame;
import com.eb.base.ai_service.llm_client.infrastructure.LlmModel;
import com.eb.base.ai_service.llm_client.infrastructure.LlmModelProvider;
import com.eb.base.ai_service.llm_client.infrastructure.ollama.OllamaClient;
import com.eb.fxbase.gui.GuiDecoratorToolBarsFx;
import com.eb.fxbase.gui.GuiPersister;
import com.eb.fxbase.gui.IC;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import javafx.stage.Window;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AiChatCtrl {

    @Getter
    private final ComboBox<LlmModel> cbModels;
    @Getter
    private final ComboBox<String> cbHosts;
    private final Stage stage;
    @Getter
    @Setter
    private LlmModel model;
    AiChatUi viewSight;
    private AiRequestController aiRequestController;
    private static final ExecutorService executor = Executors.newFixedThreadPool(4);
    @Setter
    @Getter
    private String host;
    private AiCodeGeneratorViewCtrl codeGenCtrl;
    private GuiPersister guiPersister;

    public AiChatCtrl(AiChatUi aiChatUi, Stage stage) {

        this.stage = stage;
        viewSight = aiChatUi;
        RequestService service = new RequestServiceImpl() {
        };

        List<LlmModel> models = LlmModelProvider.getCurrent().getModels();
        List<String> hosts = List.of("studio", "local");

        AiRequestController ctrl = new AiRequestController(service, response -> handleAnswer(response));
        setAiRequestController(ctrl);

        GuiDecoratorToolBarsFx decorator = new GuiDecoratorToolBarsFx();
        decorator.registerContainer("OutputToolbar", aiChatUi.getToolbarOutput());
        decorator.addToolbarButton("Send Request", IC.PLAY,    () -> sendRequest(false));
        decorator.addToolbarButton("Send Request", IC.MB_PLAY, () -> sendRequest(true));
        
        cbModels = decorator.addToolbarComboBox("Modelle", models, 182, (m)->setModelAndToolTip(m));
        cbModels.setValue(models.get(0));
        decorator.addToolbarButton("Get Ollama Models", IC.HELP_BLUE,  () -> showOllamaModelsFromClient());

        decorator.addToolbarButton("Open Codegen", IC.BOX_FLOW, () -> openCodeGenCtrl());

        cbHosts = decorator.addToolbarComboBox("Hosts", hosts, 80, (h)->setHost(h));
        cbHosts.setValue(hosts.get(1));
    }

    private void openCodeGenCtrl() {
        Stage newStage = new Stage();
        newStage.initOwner(stage);
        codeGenCtrl = new AiCodeGeneratorViewCtrl(newStage);
        codeGenCtrl.setCode(viewSight.getOutputText());
    }

    public void sendRequest(boolean appendToRequest) {
        if (aiRequestController != null) {
            String systemMsg = getInputSystemText();
            String userMsg = getInputUserText();
            // Using a default model - in a real implementation this could be configurable
            String modelName = model.getModelName();

            aiRequestController.processAiRequest(systemMsg, userMsg, modelName);
        }
    }

    public void registerAtGuiPersister(GuiPersister guiPersister) {
        this.guiPersister = guiPersister;
        guiPersister.registerControl("AiChat-CbModels", getCbModels());
        guiPersister.registerControl("AiChat-CbHosts", getCbHosts());
        guiPersister.registerControl("SplitIO", viewSight.getSplitPaneInOut());
    }

    private void setHost(String h) {

    }

    private void setModelAndToolTip(LlmModel m) {
        cbModels.getTooltip().setText(m.toLongString());
        setModel(m);
    }

    private void showOllamaModelsFromClient() {
        
        // 2. Request im Hintergrund-Thread ausführen (Blockiert nicht die UI)
        executor.execute(() -> {
            try {
                setOutputText(OllamaClient.getAvailableModelsString("ollama\t%s\t0,0\t0,0\t1\n"));
            } catch (Exception e) {

            }
        });
    }


    private void handleAnswer(AiRequestResponse response) {
        Platform.runLater(() -> {
            setOutputText(response.getResponseText());
        });
    }

    public void setAiRequestController(AiRequestController aiRequestController) {
        this.aiRequestController = aiRequestController;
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
        sendRequest(true);
    }


}
