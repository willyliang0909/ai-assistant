package com.willy.ai.assistant.core.etl;

import com.willy.ai.assistant.common.resource.file.FileInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ProcessingRuleResolver {

    private final Map<String, FileProcessingRule> rules;
    private final FileProcessingRule defaultFileProcessingRule;

    public FileProcessingRule resolve(FileInfo fileInfo) {
        return rules.getOrDefault("ruleName", defaultFileProcessingRule);
    }
}
