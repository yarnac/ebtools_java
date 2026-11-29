package com.eb.model.aichat.domain.chat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public class AiChatSerializer
{
    public static String serializeAiChatMessages(List<AiChatMessage> aiChatMessages)
    {
        ObjectMapper mapper = new ObjectMapper();

        try {
            String jsonString;
            jsonString = mapper.writeValueAsString(aiChatMessages);
            return jsonString;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
