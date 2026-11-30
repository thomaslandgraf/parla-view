package com.parlaview.parla_view.client.dto;

public record DeputadoDto(
        Long id,
        String uri,
        String nome,
        String siglaPartido,
        String uriPartido,
        String siglaUf,
        Integer idLegislatura,
        String urlFoto,
        String email
) {}