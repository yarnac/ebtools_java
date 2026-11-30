package com.eb.base.ai_service.llm_client.api;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Parameter {
    private String name;
    private Object value;

    public Parameter() {

    }

    public Parameter(String name, Object value) {
        this.name = name;
        this.value = value;
    }
}
