package com.parlaview.parla_view.client;

import com.parlaview.parla_view.client.dto.DespesaDto;
import com.parlaview.parla_view.client.dto.DespesasResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Component
public class DespesaClient {

    private final RestClient restClient;

    public DespesaClient(RestClient camaraRestClient) {
        this.restClient = camaraRestClient;
    }

    public List<DespesaDto> listar(Long deputadoId, int ano) {
        List<DespesaDto> todas = new ArrayList<>();
        int pagina = 1;

        while (true) {
            DespesasResponse response = restClient.get()
                    .uri("/deputados/{id}/despesas?ano={ano}&itens=100&pagina={pagina}",
                            deputadoId, ano, pagina)
                    .retrieve()
                    .body(DespesasResponse.class);

            if (response == null || response.dados().isEmpty()) {
                break;
            }
            todas.addAll(response.dados());

            boolean temProxima = response.links().stream()
                    .anyMatch(link -> "next".equals(link.rel()));
            if (!temProxima) {
                break;
            }
            pagina++;
        }
        return todas;
    }
}