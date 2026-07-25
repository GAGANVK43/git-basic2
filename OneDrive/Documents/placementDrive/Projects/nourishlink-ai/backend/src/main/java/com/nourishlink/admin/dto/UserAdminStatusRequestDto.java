package com.nourishlink.admin.dto;

import jakarta.validation.constraints.NotNull;

public class UserAdminStatusRequestDto {

    @NotNull(message = "Active status flag is required")
    private Boolean isActive;

    public UserAdminStatusRequestDto() {}

    public UserAdminStatusRequestDto(Boolean isActive) {
        this.isActive = isActive;
    }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
