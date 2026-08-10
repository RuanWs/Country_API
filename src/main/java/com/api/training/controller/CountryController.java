package com.api.training.controller;

import com.api.training.dto.CountryResponseDto;
import com.api.training.service.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/country")
public class CountryController {
    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/{name}")
    public ResponseEntity<CountryResponseDto> getCountryName(@PathVariable String name){
        CountryResponseDto country = countryService.getCountryByName(name);
        if(country == null){
            return ResponseEntity.notFound().build();
        }
        else{
            return ResponseEntity.ok(country);
        }
    }

}
