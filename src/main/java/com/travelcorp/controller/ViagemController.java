package com.travelcorp.controller;

import com.travelcorp.entity.StatusViagem;
import com.travelcorp.entity.Viagem;
import com.travelcorp.service.ViagemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/viagens")
public class ViagemController {

    private final ViagemService viagemService;

    public ViagemController(ViagemService viagemService) {
        this.viagemService = viagemService;
    }

    @PostMapping
    public Viagem criar(@RequestBody Viagem viagem) {
        return viagemService.criar(viagem);
    }

    @GetMapping("/{id}")
    public Viagem buscarPorId(@PathVariable Long id) {
        return viagemService.buscarPorId(id);
    }

    @GetMapping("/status/{status}")
    public List<Viagem> buscarPorStatus(@PathVariable StatusViagem status) {
        return viagemService.buscarPorStatus(status);
    }

    @PutMapping("/{id}")
    public Viagem atualizar(@PathVariable Long id, @RequestBody Viagem viagem) {
        return viagemService.atualizar(id, viagem);
    }

    @PatchMapping("/{id}/status")
    public Viagem atualizarStatus(@PathVariable Long id, @RequestParam StatusViagem status) {
        return viagemService.atualizarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id) {
        boolean removido = viagemService.excluir(id);

        if (removido) {
            return "Viagem removida com sucesso";
        }

        return "Viagem não encontrada";
    }
}
