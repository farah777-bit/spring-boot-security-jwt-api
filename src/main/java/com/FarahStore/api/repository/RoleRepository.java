package com.FarahStore.api.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.FarahStore.api.models.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
	Optional<Role> findByName (String name);
}
