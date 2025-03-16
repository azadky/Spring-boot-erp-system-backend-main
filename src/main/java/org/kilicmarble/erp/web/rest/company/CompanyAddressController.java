package org.kilicmarble.erp.web.rest.company;

import org.kilicmarble.erp.dto.request.CompanyAddressDTO;
import org.kilicmarble.erp.services.CompanyAddressService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company-address")
public class CompanyAddressController {

    private final CompanyAddressService companyAddressService;

    public CompanyAddressController(CompanyAddressService companyAddressService) {
        this.companyAddressService = companyAddressService;
    }

    @GetMapping("/{companyId}")
    public ResponseEntity<Page<CompanyAddressDTO>> getCompanyAddresses(
            @ParameterObject Pageable pageable,
            @RequestParam(value = "search", required = false) String search,
            @PathVariable("companyId") Long companyId
    ) {

        Page<CompanyAddressDTO> addressDTOS = companyAddressService.getCompanyAddresses(pageable, search, companyId);

        return ResponseEntity.ok(addressDTOS);
    }

    @PostMapping
    public ResponseEntity<CompanyAddressDTO> addCompanyAddress(
            @RequestBody CompanyAddressDTO companyAddressDTO
    ) {
        CompanyAddressDTO createdCompanyAddressDto = companyAddressService.create(companyAddressDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdCompanyAddressDto);
    }

    @PutMapping("/{addressId}")
    public ResponseEntity<CompanyAddressDTO> updateCompanyAddress(
            @PathVariable("addressId") Long addressId,
            @RequestBody CompanyAddressDTO companyAddressDTO
    ){
        CompanyAddressDTO dto = companyAddressService.update(companyAddressDTO, addressId);

        return ResponseEntity.ok(dto);
    }

    @PatchMapping("/{addressId}")
    public ResponseEntity<Void> toggleActivate(
            @PathVariable("addressId") Long addressId
    ){
        companyAddressService.toggleActivate(addressId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/set-default/{addressId}")
    public ResponseEntity<Void> changeDefaultAddress(
            @PathVariable("addressId") Long addressId
    ){
        companyAddressService.changeDefaultAddress(addressId);

        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteCompanyAddress(
            @PathVariable Long addressId
    ){
        companyAddressService.deleteById(addressId);
        return ResponseEntity.noContent().build();
    }




}

