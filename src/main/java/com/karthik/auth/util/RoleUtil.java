package com.karthik.auth.util;

import com.karthik.auth.entity.ERole;
import com.karthik.auth.entity.Role;
import com.karthik.auth.exception.RoleNotFoundException;
import com.karthik.auth.repo.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class RoleUtil {

    @Autowired
    private RoleRepository roleRepo;

    public void mapRoles(Set<String> userRoles, Set<Role> roles) {
        if (userRoles == null) {
            Role userRole = roleRepo.findByName(ERole.USER)
                    .orElseThrow(() -> new RoleNotFoundException("Role Not Found."));
            roles.add(userRole);
        } else {
            userRoles.forEach(role -> {
                        switch (role) {
                            case "ADMIN":
                                Role adminRole = roleRepo.findByName(ERole.ADMIN)
                                        .orElseThrow(() -> new RoleNotFoundException("Role Not Found."));
                                roles.add(adminRole);
                                break;
                            case "MODERATOR":
                                Role modRole = roleRepo.findByName(ERole.MODERATOR)
                                        .orElseThrow(() -> new RoleNotFoundException("Role Not Found."));
                                roles.add(modRole);
                                break;
                            default:
                                Role userRole = roleRepo.findByName(ERole.USER)
                                        .orElseThrow(() -> new RoleNotFoundException("Role Not Found."));
                                roles.add(userRole);
                        }
                    }
            );
        }
    }
}
