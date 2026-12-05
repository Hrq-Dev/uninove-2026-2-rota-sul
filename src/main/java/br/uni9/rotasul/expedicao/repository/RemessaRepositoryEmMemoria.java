package br.uni9.rotasul.expedicao.repository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import br.uni9.rotasul.expedicao.domain.Remessa;

@Repository
public class RemessaRepositoryEmMemoria implements RemessaRepository {

    private final Map<Long, Remessa> remessas = new HashMap<>();

    public RemessaRepositoryEmMemoria() {
        remessas.put(1L, new Remessa(1L, "RS-0001", LocalDate.of(2026, 8, 20), "EM_TRANSITO"));
        remessas.put(2L, new Remessa(2L, "RS-0002", LocalDate.of(2026, 8, 22), "AGUARDANDO_COLETA"));
        remessas.put(3L, new Remessa(3L, "RS-0003", LocalDate.of(2026, 8, 18), "ENTREGUE"));
    }

    @Override
    public Remessa buscarPorId(Long id) {
        return remessas.get(id);
    }
}