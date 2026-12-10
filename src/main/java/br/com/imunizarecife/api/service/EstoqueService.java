package br.com.imunizarecife.api.service;

import br.com.imunizarecife.api.domain.EstoqueUnidade;
import br.com.imunizarecife.api.repository.EstoqueUnidadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstoqueService {

    private final EstoqueUnidadeRepository estoqueUnidadeRepository;

    /**
     * Consulta o estoque disponível de uma vacina numa unidade,
     * aplicando estritamente a regra FEFO (lotes mais próximos do vencimento primeiro).
     */
    @Transactional(readOnly = true)
    public List<EstoqueUnidade> consultarEstoquePorFefo(Long unidadeId, Long imunizanteId) {
        List<EstoqueUnidade> estoqueFefo = estoqueUnidadeRepository.findEstoqueDisponivelFefo(unidadeId, imunizanteId);

        if (estoqueFefo.isEmpty()) {
            throw new RuntimeException("Não há stock disponível para este imunizante na unidade informada.");
        }

        return estoqueFefo;
    }
}