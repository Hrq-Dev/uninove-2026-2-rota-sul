package br.uni9.rotasul.expedicao.repository;

import br.uni9.rotasul.expedicao.domain.Remessa;

public interface RemessaRepository {
    Remessa buscarPorId(Long id);
}