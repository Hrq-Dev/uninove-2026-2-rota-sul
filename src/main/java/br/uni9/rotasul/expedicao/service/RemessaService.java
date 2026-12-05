package br.uni9.rotasul.expedicao.service;

import org.springframework.stereotype.Service;

import br.uni9.rotasul.expedicao.domain.Remessa;
import br.uni9.rotasul.expedicao.repository.RemessaRepository;

@Service
public class RemessaService {

    private final RemessaRepository remessaRepository;

    public RemessaService(RemessaRepository remessaRepository) {
        this.remessaRepository = remessaRepository;
    }

    public Remessa buscarPorId(Long id) {
        return remessaRepository.buscarPorId(id);
    }
}