package com.supermarket.customers.presentacion.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RequestUserDto {
    private long id;
    private String userName;
    private String names;
    private String rol;
    private String password;
    private String confirmPassword;

    public RequestUserDto(String userName, String names, String rol,String password,String confirmPassword) {
        this.userName = userName;
        this.names = names;
        this.rol = rol;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }
}
