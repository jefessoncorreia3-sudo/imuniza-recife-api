package br.com.imunizarecife.api.repository;

import br.com.imunizarecife.api.domain.Aplicacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AplicacaoRepository extends JpaRepository<Aplicacao, Integer> {
}