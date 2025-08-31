package com.poc.config.client.api;

import com.poc.config.client.configuration.CountryProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/configs")
@Slf4j
@RequiredArgsConstructor
public class SimpleController {

    private final CountryProperties countryProperties;

    @GetMapping
    public ResponseEntity<List<CountryProperties.Country>> getConfigs() {
        countryProperties.getCountries().forEach(country -> log.info("Country :{}", country));

        return ResponseEntity.ok(countryProperties.getCountries());
    }
}
