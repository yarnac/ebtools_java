package com.eb.appsfx.aiplayground.infrastructure;

import lombok.Getter;

@Getter
public class AiRequest {
    private final String systemMessage;
    private final String userMessage;
    private final String model;


    public AiRequest(String systemMessage, String userMessage, String model) {
        this.systemMessage = systemMessage;
        this.userMessage = userMessage;
        this.model = model;
    }

}
