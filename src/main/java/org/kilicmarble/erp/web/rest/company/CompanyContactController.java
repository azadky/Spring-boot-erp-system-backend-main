package org.kilicmarble.erp.web.rest.company;

import org.kilicmarble.erp.services.CompanyContactService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/company-contact")
public class CompanyContactController {

    private final CompanyContactService companyContactService;

    public CompanyContactController(CompanyContactService companyContactService) {
        this.companyContactService = companyContactService;
    }
}
