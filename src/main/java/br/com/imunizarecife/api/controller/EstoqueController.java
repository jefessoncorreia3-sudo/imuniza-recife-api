package br.com.imunizarecife.api.controller;

import br.com.imunizarecife.api.domain.EstoqueUnidade;
import br.com.imunizarecife.api.service.EstoqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estoque")
@RequiredArgsConstructor
public class EstoqueController {

    private final EstoqueService estoqueService;

    /**
     * Endpoint para consultar o estoque disponível ordenado por FEFO
     * Rota: GET /estoque/unidade/{unidadeId}/imunizante/{imunizanteId}
     */
    @GetMapping("/unidade/{unidadeId}/imunizante/{imunizanteId}")
    public ResponseEntity<List<EstoqueUnidade>> consultarEstoqueFefo(
            @PathVariable Long unidadeId,
            @PathVariable Long imunizanteId) {
        List<EstoqueUnidade> estoque = estoqueService.consultarEstoquePorFefo(unidadeId, imunizanteId);
        return ResponseEntity.ok(estoque);
    }
}