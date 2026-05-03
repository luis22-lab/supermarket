package com.supermarket.customers.presentacion.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RequestClientDto {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String type_doc;
    @NotBlank(message = "")
    @NotNull
    private String nro_doc;
    @NotBlank
    @NotNull
    private String name;
    @NotBlank
    @NotNull
    private String surname;
    @NotBlank
    private String numberPhone;
    @Email(message = "email inválido")
    @NotNull
    private String email;

    public RequestClientDto(String type_doc, String nro_doc, String name, String surname, String numberPhone,String email) {
        this.type_doc = type_doc;
        this.nro_doc = nro_doc;
        this.name = name;
        this.surname = surname;
        this.numberPhone = numberPhone;
        this.email = email;
    }

}
