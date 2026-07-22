package com.uce.taller.mcp;

import com.uce.taller.mcp.tools.McpCalculadoraTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider mcpTools(McpCalculadoraTools calculadoraTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(calculadoraTools)
                .build();
    }
}
