package com.gamelog.controller;

import com.gamelog.dto.CompanyDTO;
import com.gamelog.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("api/companies")
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    @GetMapping("/{companyId}")
    private Set<CompanyDTO> getCompanyById(@PathVariable Long companyId){
        return companyService.searchById(companyId);
    }
}
