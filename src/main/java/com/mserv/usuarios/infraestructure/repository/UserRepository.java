package com.mserv.usuarios.infraestructure.repository;

import com.mserv.usuarios.infraestructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String userEmail);
    Boolean existsByEmail(String userEmail);
}
