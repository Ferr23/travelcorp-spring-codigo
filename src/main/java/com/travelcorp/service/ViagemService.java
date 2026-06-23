package com.travelcorp.service;

import com.travelcorp.entity.StatusViagem;
import com.travelcorp.entity.Viagem;
import com.travelcorp.repository.ViagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ViagemService {

    private final ViagemRepository viagemRepository;

    public ViagemService(ViagemRepository viagemRepository) {
        this.viagemRepository = viagemRepository;
    }

    public Viagem criar(Viagem viagem) {
        return viagemRepository.save(viagem);
    }

    public Viagem buscarPorId(Long id) {
        return viagemRepository.findById(id).orElse(null);
    }

    public List<Viagem> buscarPorStatus(StatusViagem status) {
        return viagemRepository.findByStatus(status);
    }

    public Viagem atualizar(Long id, Viagem dadosAtualizados) {
        Viagem viagem = buscarPorId(id);

        if (viagem == null) {
            return null;
        }

        viagem.setNomeColaborador(dadosAtualizados.getNomeColaborador());
        viagem.setDestino(dadosAtualizados.getDestino());
        viagem.setDataInicio(dadosAtualizados.getDataInicio());
        viagem.setDataRetorno(dadosAtualizados.getDataRetorno());
        viagem.setMotivo(dadosAtualizados.getMotivo());
        viagem.setStatus(dadosAtualizados.getStatus());

        return viagemRepository.save(viagem);
    }

    public Viagem atualizarStatus(Long id, StatusViagem status) {
        Viagem viagem = buscarPorId(id);

        if (viagem == null) {
            return null;
        }

        viagem.setStatus(status);
        return viagemRepository.save(viagem);
    }

    public boolean excluir(Long id) {
        Viagem viagem = buscarPorId(id);

        if (viagem == null) {
            return false;
        }

        viagemRepository.delete(viagem);
        return true;
    }
}
