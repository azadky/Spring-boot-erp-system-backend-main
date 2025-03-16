package org.kilicmarble.erp.web.rest;

import org.kilicmarble.erp.dto.request.CountryDTO;
import org.kilicmarble.erp.services.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/country")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping
    public ResponseEntity<List<CountryDTO>> findAll() {

        List<CountryDTO> countryDTOS = countryService.findAll();

        return ResponseEntity.ok(countryDTOS);
    }
}
