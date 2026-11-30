package com.parlaview.parla_view.controller;

import com.parlaview.parla_view.client.dto.ResumoDespesasDto;
import com.parlaview.parla_view.entity.Deputado;
import com.parlaview.parla_view.service.DeputadoService;
import com.parlaview.parla_view.service.DespesaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/deputados")
public class DeputadoController {

    private final DeputadoService service;
    private final DespesaService despesaService;

    public DeputadoController(DeputadoService service, DespesaService despesaService) {
        this.service = service;
        this.despesaService = despesaService;
    }

    @GetMapping
    public List<Deputado> listar() {
        return service.listar();
    }

    @PostMapping("/sincronizar")
    public Map<String, Integer> sincronizar() {
        return Map.of("sincronizados", service.sincronizar());
    }

    @GetMapping("/{id}/resumo")
    public ResumoDespesasDto resumo(@PathVariable Long id,
                                    @RequestParam(defaultValue = "2026") int ano) {
        return despesaService.resumir(id, ano);
    }
}