package com.eb.base.extensions;

import com.eb.base.ai_service.llm_client.infrastructure.JsonUtil;

import java.util.List;

public class JsonExtensions {

    /**
     * Serialisiert String zu JSON
     */
    public static String jsonFromString(String str) {
        if (str == null) return "\"\"";
        try {
            return JsonUtil.getObjMapper().writeValueAsString(str);
        } catch (Exception e) {
            System.err.println("Error serializing string to JSON: " + e.getMessage());
            return "\"\"";
        }
    }

    /**
     * Deserialisieret JSON zu String
     */
    public static String jsonToString(String str) {
        if (StringExtensions.ebIsNilOrEmpty(str)) return "";
        try {
            return JsonUtil.getObjMapper().readValue(str, String.class);
        } catch (Exception e) {
            System.err.println("Error deserializing JSON to string: " + e.getMessage());
            return "";
        }
    }

    /**
     * Serialisiert List<String> zu JSON
     */
    public static String jsonFromStringList(List<String> str) {
        if (str == null) return "[]";
        try {
            return JsonUtil.getObjMapper().writeValueAsString(str);
        } catch (Exception e) {
            System.err.println("Error serializing list to JSON: " + e.getMessage());
            return "[]";
        }
    }

    /**
     * Deserialisieret JSON zu List<String>
     */
    public static List<String> jsonToStringList(String str) {
        if (StringExtensions.ebIsNilOrEmpty(str)) return new java.util.ArrayList<>();
        try {
            return JsonUtil.getObjMapper().readValue(str, JsonUtil.getObjMapper().getTypeFactory().constructCollectionType(List.class, String.class));
        } catch (Exception e) {
            System.err.println("Error deserializing JSON to string list: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }
}
