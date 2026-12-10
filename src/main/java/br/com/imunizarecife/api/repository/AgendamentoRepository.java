package br.com.imunizarecife.api.repository;

import br.com.imunizarecife.api.domain.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    // Ajusta o tipo do ID conforme a tua entidade (ex: Long, UUID ou Integer)
    List<Agendamento> findByUsuarioIdOrderByDataHoraDesc(Long usuarioId);
}