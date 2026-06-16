package com.patent.generator.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "generator")
public class GeneratorProperties {

    private String author = "patent-platform";
    private String parentPackage = "com.patent";
    private String moduleName = "patent";
    private String tablePrefix = "patent_";
    private boolean autoPrefix = true;
    private String outputDir = "../patent-generator-output";
    private List<String> includeTables;
}
