package com.eb.appsfx.aiplayground.gui;

import java.util.function.Consumer;

interface RequestService {
    default void sendRequest(AiRequest request, Consumer<AiRequestResponse> requestResponseConsumer)
    {
        if (requestResponseConsumer!=null)
            requestResponseConsumer.accept(new AiRequestResponse(request.getUserMessage() + "\n" + request.getSystemMessage() + "\n" + request.getModel()));
    }
}