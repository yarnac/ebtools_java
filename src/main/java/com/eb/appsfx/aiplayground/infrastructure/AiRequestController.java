package com.eb.appsfx.aiplayground.infrastructure;

import java.util.function.Consumer;

public class AiRequestController {

    private final RequestService requestService;
    private final Consumer<AiRequestResponse> requestResponseConsumer;

    public AiRequestController(RequestService requestService, Consumer<AiRequestResponse> requestResponseConsumer) {
        this.requestService = requestService;
        this.requestResponseConsumer = requestResponseConsumer;
    }

    public void processAiRequest(String systemMsg, String userMsg, String model) {
        AiRequest request = new AiRequestBuilder()
                .withSystemMessage(systemMsg)
                .withUserMessage(userMsg)
                .withModel(model)
                .build();

        requestService.sendRequest(request, requestResponseConsumer);
    }

    public static class AiRequestBuilder {
        private String systemMessage;
        private String userMessage;
        private String model;

        public AiRequestBuilder withSystemMessage(String systemMessage) {
            this.systemMessage = systemMessage;
            return this;
        }

        public AiRequestBuilder withUserMessage(String userMessage) {
            this.userMessage = userMessage;
            return this;
        }

        public AiRequestBuilder withModel(String model) {
            this.model = model;
            return this;
        }

        public AiRequest build() {
            return new AiRequest(systemMessage, userMessage, model);
        }
    }
}
