package com.mserv.usuarios.infraestructure.persistence.entity;

import com.mserv.usuarios.infraestructure.persistence.entity.ProfileEntity;
import com.mserv.usuarios.infraestructure.persistence.enume.RoleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name="usuarios")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false, length=255)
    private String name;

    @Column(unique=true, nullable=false, length=255)
    private String email;

    @Column(nullable=false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private RoleType role;

    @Column(nullable=false)
    private Boolean active;

    @Column(nullable=false, updatable = false)
    private Instant createAt;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private ProfileEntity profile;

    @PrePersist
    protected void onCreate() {
        if (createAt == null) {
            createAt = Instant.now();
        }
        if (active == null) {
            active = true;
        }
        if (role == null) {
            role = RoleType.USER;
        }
    }
}