package com.eb.model.aichat.domain.chat;

import com.eb.base.ai_service.llm_client.infrastructure.JsonUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.List;

public class AiChatSerializer
{
    public static String serializeAiChatMessages(List<AiChatMessage> aiChatMessages)
    {
        try {
            String jsonString;
            jsonString = JsonUtil.getObjMapper().writeValueAsString(aiChatMessages);
            return jsonString;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
