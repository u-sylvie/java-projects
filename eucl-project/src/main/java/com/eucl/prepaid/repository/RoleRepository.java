package com.eucl.prepaid.repository;

import com.eucl.prepaid.entity.Role;
import com.eucl.prepaid.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
