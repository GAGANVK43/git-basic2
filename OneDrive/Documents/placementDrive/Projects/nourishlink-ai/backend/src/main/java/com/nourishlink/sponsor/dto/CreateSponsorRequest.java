package com.nourishlink.sponsor.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateSponsorRequest {

    @NotBlank(message = "Company / Organization name is required")
    private String companyName;

    private String csrTaxId;

    public CreateSponsorRequest() {}

    public CreateSponsorRequest(String companyName, String csrTaxId) {
        this.companyName = companyName;
        this.csrTaxId = csrTaxId;
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCsrTaxId() { return csrTaxId; }
    public void setCsrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; }
}
