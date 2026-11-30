package com.parlaview.parla_view.service;

import com.parlaview.parla_view.client.DespesaClient;
import com.parlaview.parla_view.client.dto.DespesaDto;
import com.parlaview.parla_view.client.dto.ResumoDespesasDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DespesaService {

    private final DespesaClient client;

    public DespesaService(DespesaClient client) {
        this.client = client;
    }

    public ResumoDespesasDto resumir(Long deputadoId, int ano) {
        List<DespesaDto> despesas = client.listar(deputadoId, ano);

        BigDecimal totalDocumentos = despesas.stream()
                .map(DespesaDto::valorDocumento)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalLiquido = despesas.stream()
                .map(DespesaDto::valorLiquido)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> porTipo = despesas.stream()
                .collect(Collectors.groupingBy(
                        DespesaDto::tipoDespesa,
                        Collectors.reducing(BigDecimal.ZERO, DespesaDto::valorDocumento, BigDecimal::add)));

        return new ResumoDespesasDto(deputadoId, ano, despesas.size(),
                totalDocumentos, totalLiquido, porTipo);
    }
}