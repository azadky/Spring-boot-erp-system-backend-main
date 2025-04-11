package org.kilicmarble.erp.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class CompanyContactDTO {

    private Long id;

    @NotNull
    private String fullName;

    private String jobTitle;

    @NotNull
    @Email
    private String email;

    @NotNull
    private String phone;

    private String address;

    private String notes;

    private String companyName;

    private Long companyId;

    private Boolean isDefault;

    public CompanyContactDTO() {
    }

    public CompanyContactDTO(Long id, String fullName, String jobTitle, String email, String phone, String address, String notes, String companyName, Long companyId, boolean isDefault) {
        this.id = id;
        this.fullName = fullName;
        this.jobTitle = jobTitle;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.notes = notes;
        this.companyName = companyName;
        this.companyId = companyId;
        this.isDefault = isDefault;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public boolean getIsDefault() {
        return isDefault != null ? isDefault : false;
    }

    public void setIsDefault(boolean aDefault) {
        isDefault = aDefault;
    }
}
