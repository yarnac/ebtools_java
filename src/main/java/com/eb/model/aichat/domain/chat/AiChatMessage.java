package com.eb.model.aichat.domain.chat;

import lombok.Getter;
import lombok.Setter;

public class AiChatMessage {
    @Getter @Setter
    private String systemQuestion;
    @Getter @Setter
    private String userQuestion;
    @Getter @Setter
    private String result;
    @Getter @Setter
    private String model;

    private java.time.OffsetDateTime start;
    private java.time.OffsetDateTime stop;

    @Getter @Setter
    private String storedAnswer;
    @Getter @Setter
    private int userErsteZeile;
    @Getter @Setter
    private int outputErsteZeile;
    @Getter @Setter
    private int id;

    // C# static flags
    public static boolean showUserQuestion = false;
    public static boolean showModel = false;

    private AiSession session;
    @Getter @Setter
    private int inputTokens;
    @Getter @Setter
    private int outputTokens;
    @Getter @Setter
    private int totalTokens;
    @Getter @Setter
    private String version;

    // Not serialized in C# via [JsonIgnore]
    private AiChat chat;

    private String title;

    public AiChatMessage() {
    }

    public AiChatMessage(String systemQuestion, String userQuestion, String model, String result) {
        this.session = new AiSession();
        this.session.setName("New Session");
        this.session.addSystemMessage(systemQuestion);
        this.session.addUserMessage(userQuestion);

        this.systemQuestion = systemQuestion;
        this.userQuestion = userQuestion;
        this.model = model;
        this.result = result;
    }


    public String getAnswer() {
        if (storedAnswer != null) return storedAnswer;
        if (result == null) return "Kein Output erhalten";

        // Minimal Java port: full JSON parsing from C# omitted here.
        // Keep behavior safe; caller may still store parsed answer into storedAnswer.
        return result;
    }

    public String getModelNameFromResult() {
        // Minimal port: not implemented; return "unknown" like C# catch.
        return "unknown";
    }

    @Override
    public String toString() {
        if (title != null && !title.isBlank()) return title;

        StringBuilder sb = new StringBuilder();
        sb.append(id);

        if (showModel) {
            sb.append(" ").append(model).append(": ");
        }

        if (showUserQuestion) {
            if (userQuestion != null) sb.append(" ").append(userQuestion.trim());
        } else {
            String ans = getAnswer();
            if (ans != null && !ans.trim().isEmpty()) sb.append(" ").append(ans.trim());
            else sb.append(" unknown");
        }

        String res = sb.toString().trim();
        if (res.length() > 100) return res.substring(0, 100);
        return res;
    }
}
