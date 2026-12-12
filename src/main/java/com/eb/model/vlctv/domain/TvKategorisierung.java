package com.eb.model.vlctv.domain;

import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class TvKategorisierung {

    private List<String> kategorien = new ArrayList<>();
    private List<String> items = new ArrayList<>();
    private Map<String, List<String>> itemToKategorien = new HashMap<>();
}
