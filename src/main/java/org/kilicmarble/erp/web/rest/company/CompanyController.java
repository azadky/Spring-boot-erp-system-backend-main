package org.kilicmarble.erp.web.rest.company;

import org.kilicmarble.erp.dto.request.CompanyAddressDTO;
import org.kilicmarble.erp.dto.request.CompanyDTO;
import org.kilicmarble.erp.services.CompanyService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('COMPANY_ACTIONS')")
    public ResponseEntity<Page<CompanyDTO>> getAllCompanies(
            @ParameterObject Pageable pageable,
            @RequestParam("search") String search
    ){
        Page<CompanyDTO> companyDTOList = companyService.getAll(pageable, search);
        return ResponseEntity.ok(companyDTOList);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('COMPANY_ACTIONS')")
    public ResponseEntity<CompanyDTO> getCompanyById(@PathVariable Long id) {
        CompanyDTO companyDTO = companyService.getById(id);
        return ResponseEntity.ok(companyDTO);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('COMPANY_ACTIONS')")
    public ResponseEntity<CompanyDTO> updateCompany(
            @RequestBody CompanyDTO companyDTO,
            @PathVariable Long id
    ) {
        CompanyDTO companyDTOSaved = companyService.update(companyDTO,id);
        return ResponseEntity.status(HttpStatus.OK).body(companyDTOSaved);
    }


    @PostMapping
    @PreAuthorize("hasAnyAuthority('COMPANY_ACTIONS')")
    public ResponseEntity<CompanyDTO> addCompany(@RequestBody CompanyDTO companyDTO) {
        CompanyDTO companyDTOCreated = companyService.create(companyDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(companyDTOCreated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('COMPANY_ACTIONS')")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/change-image/{companyId}")
    public ResponseEntity<Void> changeCompanyLogo(
            @PathVariable("companyId") Long companyId,
            @RequestPart("logo") MultipartFile logo
    ){
        companyService.updateLogo(companyId, logo);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/addresses/{companyId}")
    public ResponseEntity<List<CompanyAddressDTO>> getCompanyAddresses(
            @PathVariable("companyId") Long companyId,
            @RequestParam("search") String search,
            @ParameterObject Pageable pageable
    ){
//        List<CompanyAddressDTO> companyAddressDTOS = companyService.getCompanyAddresses(
//                companyId,
//                search,
//                pageable
//        );
        return null;
    }
}
