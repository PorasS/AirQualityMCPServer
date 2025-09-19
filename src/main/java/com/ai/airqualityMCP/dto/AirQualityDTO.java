package com.ai.airqualityMCP.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AirQualityDTO(int overall_aqi, Concentration CO, Concentration NO2,
                            Concentration O3, Concentration SO2,
                            @JsonProperty("PM2.5") Concentration PM25,
                            Concentration PM10){}
