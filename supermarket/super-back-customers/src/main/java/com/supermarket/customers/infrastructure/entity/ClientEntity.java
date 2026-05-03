package com.supermarket.customers.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="cliente")
@NoArgsConstructor
@Data
public class ClientEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name="id_cliente")
        private long id_client;
        @Column(name="tipo_documento")
        private String type_doc;
        @Column(name="nro_documento")
        private String nro_doc;
        @Column(name="nombres")
        private String name;
        @Column(name="apellidos")
        private String surname;
        @Column(name="telefono")
        private String numberPhone;
        @Column(name="email")
        private String email;

}
