package com.parlaview.parla_view.client.dto;

import java.util.List;

public record DeputadosResponse(
        List<DeputadoDto> dados,
        List<LinkDto> links
) {}