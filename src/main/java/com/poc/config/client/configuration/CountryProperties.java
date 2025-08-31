package com.poc.config.client.configuration;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.time.Instant;
import java.util.List;

@Data
@RefreshScope
@ConfigurationProperties
public class CountryProperties {

    private List<Country> countries;

    @Data
    public static class Country{

        private String code;
        private String codeAlpha3;
        private String name;
        private String currency;
        private boolean active;
        private Instant updatedAt;
    }
}
