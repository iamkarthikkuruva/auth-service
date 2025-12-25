package com.karthik.auth.entity;

import lombok.Getter;

import java.util.Set;

@Getter
public enum ERole {
    ADMIN(Set.of(Permission.READ, Permission.WRITE, Permission.DELETE)),
    MODERATOR(Set.of(Permission.READ, Permission.WRITE)),
    USER(Set.of(Permission.READ));

    private final Set<Permission> permissions;

    ERole(Set<Permission> permissions) {
        this.permissions = permissions;
    }

}
