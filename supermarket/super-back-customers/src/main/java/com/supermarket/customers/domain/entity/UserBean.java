package com.supermarket.customers.domain.entity;

import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserBean implements User{

    private long id;
    private String userName;
    private String password;
    private String names;
    private String rol;
    private Boolean active;
    private Integer failedAttemps;
    private Boolean locked;
    private Instant lockUntil;
    private Boolean mustChangePassword;
    private Instant lastLoginAt;

}
