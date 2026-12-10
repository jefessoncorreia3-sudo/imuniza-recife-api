package br.com.imunizarecife.api.controller;

import br.com.imunizarecife.api.domain.Agendamento;
import br.com.imunizarecife.api.domain.Aplicacao;
import br.com.imunizarecife.api.dto.*;
import br.com.imunizarecife.api.service.ImunizacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ImunizacaoController {

    private final ImunizacaoService imunizacaoService;

    @GetMapping("/estoque")
    public ResponseEntity<List<EstoqueResponseDTO>> getEstoque() {
        return ResponseEntity.ok(imunizacaoService.listarEstoqueDisponivel());
    }

    @PostMapping("/agendamentos")
    public ResponseEntity<AgendamentoResponseDTO> postAgendamento(@RequestBody AgendamentoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(imunizacaoService.criarAgendamento(request));
    }

    @GetMapping("/agendamentos/{usuarioId}")
    public ResponseEntity<List<Agendamento>> getAgendamentosUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(imunizacaoService.listarAgendamentosPorUsuario(usuarioId));
    }

    @PostMapping("/aplicacoes")
    public ResponseEntity<Aplicacao> postAplicacao(@RequestBody AplicacaoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(imunizacaoService.registrarAplicacaoFefo(request));
    }
}