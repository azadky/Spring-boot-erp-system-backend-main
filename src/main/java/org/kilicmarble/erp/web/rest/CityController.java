package org.kilicmarble.erp.web.rest;

import org.kilicmarble.erp.dto.request.CityDTO;
import org.kilicmarble.erp.services.CityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/city")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping("/by-country/{countryId}")
    public ResponseEntity<List<CityDTO>> findByCountry(
            @PathVariable Long countryId
    ){
        List<CityDTO> cities = cityService.findAllByCountry(countryId);
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CityDTO> createCity(@RequestBody CityDTO cityDTO){
        return new ResponseEntity<>(cityService.create(cityDTO), HttpStatus.CREATED);
    }
}
