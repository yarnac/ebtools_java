package com.eb.apps.snippets.domain;

import com.eb.base.ai_service.llm_client.infrastructure.JsonUtil;

import java.io.File;
import java.io.IOException;

public class SnippetTreeRepository {
    String fileName;

    public SnippetTreeRepository(String fileName) {
        this.fileName = fileName;
    }

    public SnippetTree loadSnippetTree() {
        try {
            return JsonUtil.getObjMapper().readValue(new File(fileName), SnippetTree.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveSnippetTree(SnippetTree snippetTree) {
        try {
            JsonUtil.getObjMapper().writeValue(new File(fileName), snippetTree);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
