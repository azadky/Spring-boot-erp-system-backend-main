package org.kilicmarble.erp.dto.response;

import org.kilicmarble.erp.domain.user.Permission;
import org.kilicmarble.erp.domain.user.Role;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class PermissionDTO {
    private final static long serialVersionUID = 1L;
    private Long id;
    private String permissionName;
    private String description;
    private String path;
    private String method;

    private Set<RoleDTO> roles = new HashSet<>();

    public PermissionDTO() {
    }

    public PermissionDTO(Permission permission) {
        this.id = permission.getId();
        this.permissionName = permission.getPermissionName();
        this.description = permission.getDescription();
        this.path = permission.getPath();
        this.method = permission.getMethod();
        for (Role role : permission.getRoles()) {
            addRole(new RoleDTO(role));
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPermissionName() {
        return permissionName;
    }

    public void setPermissionName(String permissionName) {
        this.permissionName = permissionName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Set<RoleDTO> getRoles() {
        return roles;
    }

    public void setRoles(Set<RoleDTO> roles) {
        this.roles = roles;
    }

    public void addRole(RoleDTO role){
        this.roles.add(role);
    }
}
