package com.eb.model.aichat.domain.context;

import com.eb.base.ai_service.llm_client.infrastructure.JsonUtil;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ContextManager {

    private final String contextFilePath;
    private List<ContextWithFiles> availableKontexte = new ArrayList<>();

    public List<String> getRootKnoten()
    {
        return availableKontexte
                .stream()
                .map(ContextWithFiles::getKnoten)
                .collect(Collectors.toList());

    }

    public ContextManager(String filePath) {
        contextFilePath = filePath;
        readKontexte();
    }

    public void writeKontexte() throws IOException {
        String json = JsonUtil.getObjMapper().writeValueAsString(availableKontexte);
        Files.writeString(Paths.get(contextFilePath), json, StandardCharsets.UTF_8);
    }

    public void readKontexte() {
        File file = Paths.get(contextFilePath).toFile();
        if (!file.exists()) {
            availableKontexte = new ArrayList<>();
            return;
        }
        try {
            String json = Files.readString(file.toPath(), StandardCharsets.UTF_8);
            CollectionType type = JsonUtil.getObjMapper().getTypeFactory().constructCollectionType(List.class, ContextWithFiles.class);
            this.availableKontexte = JsonUtil.getObjMapper().readValue(json, type);
        } catch (Exception e) {
            this.availableKontexte = new ArrayList<>();
        }
    }

    public List<String> getKnoten() {
        return availableKontexte
                .stream()
                .map(ContextWithFiles::getKnoten)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
    }

    public ContextWithFiles getContext(String contextName) {
        if (contextName == null || contextName.isEmpty()) {
            return null;
        }
        return availableKontexte
                .stream()
                .filter(x -> contextName.equals(x.getName()))
                .findFirst()
                .orElse(null);
    }

    public List<ContextWithFiles> getContextList() {
        return availableKontexte;
    }

}
