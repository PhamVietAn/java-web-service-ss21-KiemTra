package com.example.base_spring_boot.services;

import com.example.base_spring_boot.constants.RoleName;
import com.example.base_spring_boot.models.entities.Role;

public interface IRoleService {
    Role findByRoleName(RoleName roleName);
}
