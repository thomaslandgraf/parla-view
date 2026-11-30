package com.parlaview.parla_view.client;

import com.parlaview.parla_view.client.dto.DeputadoDto;
import com.parlaview.parla_view.client.dto.DeputadosResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class DeputadoClient {

    private final RestClient restClient;

    public DeputadoClient(RestClient camaraRestClient) {
        this.restClient = camaraRestClient;
    }

    public List<DeputadoDto> listar() {
        DeputadosResponse response = restClient.get()
                .uri("/deputados?ordem=ASC&ordenarPor=nome")
                .retrieve()
                .body(DeputadosResponse.class);

        return response == null ? List.of() : response.dados();
    }
}
