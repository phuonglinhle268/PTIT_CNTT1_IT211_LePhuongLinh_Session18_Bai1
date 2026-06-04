package org.example.java_web_service_session18_bai1.repository;


import org.example.java_web_service_session18_bai1.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
    public Role findByRoleName(String roleName);
}