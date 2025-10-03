package com.mserv.usuarios.infraestructure.repository;

import com.mserv.usuarios.domain.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
