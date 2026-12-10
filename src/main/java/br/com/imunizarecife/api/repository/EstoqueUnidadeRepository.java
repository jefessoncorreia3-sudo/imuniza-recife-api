package br.com.imunizarecife.api.repository;

import br.com.imunizarecife.api.domain.EstoqueUnidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstoqueUnidadeRepository extends JpaRepository<EstoqueUnidade, Long> {

    /**
     * Consulta FEFO: Retorna o estoque disponível de um imunizante em uma unidade,
     * ordenando do lote com a validade mais próxima (primeiro a expirar) para o mais distante.
     */
    @Query("SELECT e FROM EstoqueUnidade e JOIN e.lote l " +
            "WHERE e.unidade.id = :unidadeId " +
            "AND l.imunizante.id = :imunizanteId " +
            "AND e.quantidadeDisponivel > 0 " +
            "ORDER BY l.dataValidade ASC")
    List<EstoqueUnidade> findEstoqueDisponivelFefo(
            @Param("unidadeId") Long unidadeId,
            @Param("imunizanteId") Long imunizanteId
    );

    /**
     * Retorna todo o estoque disponível com os detalhes unidos para exibição geral.
     */
    @Query("SELECT e FROM EstoqueUnidade e " +
            "JOIN FETCH e.unidade u " +
            "JOIN FETCH e.lote l " +
            "JOIN FETCH l.imunizante i " +
            "WHERE e.quantidadeDisponivel > 0")
    List<EstoqueUnidade> findAllDisponiveisComDetalhes();
}