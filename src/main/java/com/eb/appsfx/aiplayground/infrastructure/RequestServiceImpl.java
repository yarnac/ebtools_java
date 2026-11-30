package com.eb.appsfx.aiplayground.infrastructure;

import com.eb.base.ai_service.llm_client.api.LlmRequest;
import com.eb.base.ai_service.llm_client.api.LlmRequestService;
import com.eb.base.ai_service.llm_client.api.LlmResponse;

import java.awt.*;
import java.util.function.Consumer;

public class RequestServiceImpl implements RequestService {

    @Override
    public void sendRequest(AiRequest request, Consumer<AiRequestResponse> requestResponseConsumer) {
        LlmRequest llmRequest = LlmRequest.builder()
                .addSystemMsg(request.getSystemMessage())
                .addUserMsg(request.getUserMessage())
                .setModel(request.getModel())
                .build();

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                LlmResponse response = LlmRequestService.sendRequest(llmRequest);
                requestResponseConsumer.accept(new AiRequestResponse(response.getAnswer()));
            }
        });
    }
}