package org.kilicmarble.erp.dto.response;

import org.kilicmarble.erp.domain.user.Role;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class RoleDTO {
    private Long id;
    private String roleName;
    private String description;
    private Map<String, String> permissions = new HashMap<String, String>();

    public RoleDTO() {
    }

    public RoleDTO(Role role) {
        id = role.getId();
        this.roleName = role.getRoleName();
        description = role.getDescription();
    }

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

    public Map<String, String> getPermissions() {
        return permissions;
    }

    public void setPermissions(Map<String, String> permissions) {
        this.permissions = permissions;
    }

    public void addPermission(String key, String value) {
        permissions.put(key, value);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
