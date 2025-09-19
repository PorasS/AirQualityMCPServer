package com.ai.airqualityMCP.service;

import com.ai.airqualityMCP.dto.AirQualityDTO;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AirQualityService {

    private static final String BASE_URL = "https://api.api-ninjas.com/v1/airquality";
    private final RestClient restClient;
    private String api_key = "<Add Your API KEY Here>";

    public AirQualityService() {
        restClient = RestClient.builder().
                baseUrl(BASE_URL)
                .defaultHeader("X-Api-Key", api_key)
                .build();
    }

    @Tool(description = "GET air quality details for a specific city")
    public String getAQByCity(String city) {
        var airQualityDetails = restClient.get()
                .uri("?city=" + city).
                retrieve().
                body(AirQualityDTO.class);

        String AQIText = String.format("AQI for city %s:" +
                        "CO: {Concentration : %s, api : %s}" +
                        "PM10: {Concentration : %s, api : %s}" +
                        "SO2: {Concentration : %s, api : %s}" +
                        "PM2.5: {Concentration : %s, api : %s}" +
                        "O3: {Concentration : %s, api : %s}" +
                        "NO2: {Concentration : %s, api : %s}" +
                        "overall_aqi: %s", city,
                airQualityDetails.CO().concentration(), airQualityDetails.CO().api(),
                airQualityDetails.PM10().concentration(), airQualityDetails.PM10().api(),
                airQualityDetails.SO2().concentration(), airQualityDetails.SO2().api(),
                airQualityDetails.PM25().concentration(), airQualityDetails.PM25().api(),
                airQualityDetails.O3().concentration(), airQualityDetails.O3().api(),
                airQualityDetails.NO2().concentration(), airQualityDetails.NO2().api(),
                airQualityDetails.overall_aqi());

        return AQIText;
    }

    public static void main(String[] args) {
        AirQualityService airQualityService = new AirQualityService();
        String res = airQualityService.getAQByCity("mumbai");
        System.out.println(res);
    }

}
