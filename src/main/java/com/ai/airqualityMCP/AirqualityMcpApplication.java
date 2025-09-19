package com.ai.airqualityMCP;

import com.ai.airqualityMCP.service.AirQualityService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AirqualityMcpApplication {

    public static void main(String[] args) {
        SpringApplication.run(AirqualityMcpApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider AQTools(AirQualityService airQualityService) {
        return MethodToolCallbackProvider.builder().toolObjects(airQualityService).build();
    }

}
