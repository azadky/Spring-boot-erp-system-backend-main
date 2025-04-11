package org.kilicmarble.erp.web.rest.company;

import org.kilicmarble.erp.dto.request.CompanyContactDTO;
import org.kilicmarble.erp.services.CompanyContactService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/company-contact")
public class CompanyContactController {

    private final CompanyContactService companyContactService;

    public CompanyContactController(CompanyContactService companyContactService) {
        this.companyContactService = companyContactService;
    }


    @GetMapping("/{companyId}")
    public ResponseEntity<Page<CompanyContactDTO>> getCompanyContactsByCompanyIdPaginated(
            @PathVariable("companyId") Long companyId,
            @ParameterObject Pageable pageable,
            @RequestParam(value = "search", required = false) String search
    ){

        Page<CompanyContactDTO> companyContactDTOS = companyContactService
                .getAllPaginated(pageable, search, companyId);

        return ResponseEntity.ok(companyContactDTOS);
    }

    @GetMapping("/contact/{contactId}")
    public ResponseEntity<CompanyContactDTO> getCompanyContactById(
            @PathVariable("contactId") Long contactId
    ) {
        CompanyContactDTO companyContactDTO  = companyContactService.getDtoById(contactId);

        return ResponseEntity.ok(companyContactDTO);
    }

    @PostMapping("/{companyId}")
    public ResponseEntity<CompanyContactDTO> create(
            @RequestBody CompanyContactDTO companyContactDTO,
            @PathVariable Long companyId
    ){
        CompanyContactDTO dto = companyContactService.create(companyContactDTO, companyId);
        return ResponseEntity.ok(dto);
    }


    @PutMapping
    public ResponseEntity<CompanyContactDTO> update(
            @RequestBody CompanyContactDTO companyContactDTO
    ){
        companyContactService.update(companyContactDTO);
        return ResponseEntity.ok(companyContactDTO);
    }

    @PatchMapping("/set-default/{companyId}")
    public ResponseEntity<Void> setDefaultContact(
            @PathVariable Long companyId,
            @RequestParam(value = "contactId", required = true) Long contactId
    ) {
        companyContactService.setDefaultContact(companyId, contactId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{companyId}")
    public ResponseEntity<Void> deleteContact(
            @PathVariable Long companyId,
            @RequestParam("contactId") Long contactId
    ){
        companyContactService.delete(companyId, contactId);
        return ResponseEntity.noContent().build();
    }



}
