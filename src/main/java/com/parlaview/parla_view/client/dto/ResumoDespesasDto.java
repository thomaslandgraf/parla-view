package com.parlaview.parla_view.client.dto;

import java.math.BigDecimal;
import java.util.Map;

public record ResumoDespesasDto(
        Long deputadoId,
        int ano,
        int quantidade,
        BigDecimal totalDocumentos,
        BigDecimal totalLiquido,
        Map<String, BigDecimal> documentosPorTipo
) {}
