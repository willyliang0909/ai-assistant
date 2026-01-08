package com.willy.ai.assistant.core.etl.reader.json;

import org.springframework.ai.reader.JsonMetadataGenerator;

import java.util.Map;

public class RawJsonMetadataGenerator implements JsonMetadataGenerator {
    @Override
    public Map<String, Object> generate(Map<String, Object> jsonMap) {
        return Map.of("raw", jsonMap);
    }
}
