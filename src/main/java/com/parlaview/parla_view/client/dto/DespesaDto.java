package com.parlaview.parla_view.client.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DespesaDto(
        Integer ano,
        Integer mes,
        String tipoDespesa,
        String codDocumento,
        String tipoDocumento,
        LocalDateTime dataDocumento,
        String numDocumento,
        BigDecimal valorDocumento,
        String urlDocumento,
        String nomeFornecedor,
        String cnpjCpfFornecedor,
        BigDecimal valorLiquido,
        BigDecimal valorGlosa
) {}