package com.parlaview.parla_view.service;

import com.parlaview.parla_view.client.DeputadoClient;
import com.parlaview.parla_view.client.dto.DeputadoDto;
import com.parlaview.parla_view.entity.Deputado;
import com.parlaview.parla_view.repository.DeputadoRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeputadoService {

    private final DeputadoClient client;
    private final DeputadoRepository repository;

    public DeputadoService(DeputadoClient client, DeputadoRepository repository) {
        this.client = client;
        this.repository = repository;
    }

    @Transactional
    public int sincronizar() {
        List<Deputado> deputados = client.listar().stream()
                .map(this::toEntity)
                .toList();
        repository.saveAll(deputados);
        return deputados.size();
    }

    public List<Deputado> listar() {
        return repository.findAll(Sort.by("nome"));
    }

    private Deputado toEntity(DeputadoDto dto) {
        Deputado d = new Deputado();
        d.setId(dto.id());
        d.setNome(dto.nome());
        d.setSiglaPartido(dto.siglaPartido());
        d.setSiglaUf(dto.siglaUf());
        d.setIdLegislatura(dto.idLegislatura());
        d.setUrlFoto(dto.urlFoto());
        d.setEmail(dto.email());
        return d;
    }
}