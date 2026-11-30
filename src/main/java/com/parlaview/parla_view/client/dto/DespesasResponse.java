package com.parlaview.parla_view.client.dto;

import java.util.List;

public record DespesasResponse(
        List<DespesaDto> dados,
        List<LinkDto> links
) {}
