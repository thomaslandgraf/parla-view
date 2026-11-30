package com.parlaview.parla_view.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "deputado")
@Getter
@Setter
@NoArgsConstructor
public class Deputado {

    @Id
    private Long id;

    private String nome;
    private String siglaPartido;
    private String siglaUf;
    private Integer idLegislatura;
    private String urlFoto;
    private String email;
}