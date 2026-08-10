package com.api.training.service;

import com.api.training.dto.CountryResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Service
public class CountryService {
    private final RestClient restClient;

    public CountryService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.baseUrl("https://countries.dev").build();
    }
    public CountryResponseDto getCountryByName(String countryName) {
        try {
            CountryResponseDto[] response = restClient.get()
                    .uri("/name/{country}",countryName)
                    .retrieve()
                    .body(CountryResponseDto[].class);

            if(response != null && response.length > 0){
                return response[0];
            }
            return null;
        }
        catch (HttpClientErrorException.NotFound e){
            return null;
        }

    }
}
