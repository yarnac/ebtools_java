package com.eb.appsfx.aiplayground.infrastructure;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AiRequestResponse {
    private String responseText;

    public AiRequestResponse(String responseText) {
        this.responseText = responseText;
    }
}
