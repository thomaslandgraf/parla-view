package com.parlaview.parla_view.controller;

import com.parlaview.parla_view.entity.Deputado;
import com.parlaview.parla_view.service.DeputadoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/deputados")
public class DeputadoController {

    private final DeputadoService service;

    public DeputadoController(DeputadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Deputado> listar() {
        return service.listar();
    }

    @PostMapping("/sincronizar")
    public Map<String, Integer> sincronizar() {
        return Map.of("sincronizados", service.sincronizar());
    }
}