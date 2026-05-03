package com.supermarket.customers.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClientBean implements Client{
    private int id_client;
    private String type_doc;
    private String nro_doc;
    private String name;
    private String surname;
    private long numberPhone;
    private String email;

    public ClientBean(String type_doc, String nro_doc, String name, String surname, long numberPhone,String email) {
        this.type_doc = type_doc;
        this.nro_doc = nro_doc;
        this.name = name;
        this.surname = surname;
        this.numberPhone = numberPhone;
        this.email = email;
    }

}
