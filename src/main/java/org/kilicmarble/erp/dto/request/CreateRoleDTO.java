package org.kilicmarble.erp.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CreateRoleDTO {

    public static class PermissionInnerDTO{
        @NotNull
        private String value;

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    @NotNull
    private String roleName;
    private String description;
    private List<PermissionInnerDTO> permissions = new ArrayList<>();

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<PermissionInnerDTO> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<PermissionInnerDTO> permissions) {
        this.permissions = permissions;
    }
}
