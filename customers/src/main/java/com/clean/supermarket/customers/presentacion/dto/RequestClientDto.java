package com.clean.supermarket.customers.presentacion.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestClientDto {

    private String type_doc;
    private String nro_doc;
    private String name;
    private String surname;
    private long numberPhone;
    private String email;

    public RequestClientDto(String type_doc, String nro_doc, String name, String surname, long numberPhone,String email) {
        this.type_doc = type_doc;
        this.nro_doc = nro_doc;
        this.name = name;
        this.surname = surname;
        this.numberPhone = numberPhone;
    }

}
