package com.eb.apps.doubletten.actual.duplicates.api;

import java.util.List;

public interface IDuplikatContainer {
    String getLabel();
    Object getKey();
    List<String> getDuplikate();
}
