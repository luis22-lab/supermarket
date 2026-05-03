package com.supermarket.customers.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name="usuario_app")
@NoArgsConstructor
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_usuario")
    private long id;
    private String userName;
    private String password;
    @Column(name="nombres")
    private String names;
    private String rol;
    @Column(name="activo")
    private boolean active;
    @Column(name="failed_attempts")
    @Version
    private Integer failedAttemps;
    private Boolean locked;
    @Column(name="lock_until")
    private Instant lockUntil;
    @Column(name="must_change_password")
    private Boolean mustChangePassword;
    @Column(name="last_login_at")
    private Instant lastLoginAt;
    

}
