package br.com.imunizarecife.api.service;

import br.com.imunizarecife.api.domain.Agendamento;
import br.com.imunizarecife.api.domain.Aplicacao;
import br.com.imunizarecife.api.domain.EstoqueUnidade;
import br.com.imunizarecife.api.dto.AgendamentoRequestDTO;
import br.com.imunizarecife.api.dto.AgendamentoResponseDTO;
import br.com.imunizarecife.api.dto.AplicacaoRequestDTO;
import br.com.imunizarecife.api.dto.EstoqueResponseDTO;
import br.com.imunizarecife.api.repository.AgendamentoRepository;
import br.com.imunizarecife.api.repository.AplicacaoRepository;
import br.com.imunizarecife.api.repository.EstoqueUnidadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImunizacaoService {

    private final EstoqueUnidadeRepository estoqueRepository;
    private final AgendamentoRepository agendamentoRepository;
    private final AplicacaoRepository aplicacaoRepository;

    @Transactional(readOnly = true)
    public List<EstoqueResponseDTO> listarEstoqueDisponivel() {
        return estoqueRepository.findAllDisponiveisComDetalhes().stream()
                .map(e -> new EstoqueResponseDTO(
                        e.getId(),
                        e.getUnidade().getNome(),
                        e.getUnidade().getBairro(),
                        e.getLote().getImunizante().getNomeVacina(),
                        e.getQuantidadeDisponivel()
                ))
                .toList();
    }

    @Transactional
    public AgendamentoResponseDTO criarAgendamento(AgendamentoRequestDTO dto) {
        Agendamento agendamento = new Agendamento();
        Agendamento salvo = agendamentoRepository.save(agendamento);
        return new AgendamentoResponseDTO("Agendamento realizado com sucesso!", salvo);
    }

    @Transactional(readOnly = true)
    public List<Agendamento> listarAgendamentosPorUsuario(Long usuarioId) {
        return agendamentoRepository.findByUsuarioIdOrderByDataHoraDesc(usuarioId);
    }

    @Transactional
    public Aplicacao registrarAplicacaoFefo(AplicacaoRequestDTO dto) {
        Long agendamentoId;
        try {
            agendamentoId = Long.valueOf(dto.agendamentoId());
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID de agendamento inválido.");
        }

        Agendamento agendamento = agendamentoRepository.findById(agendamentoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agendamento não encontrado."));

        if (!"AGENDADO".equalsIgnoreCase(agendamento.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este agendamento já foi concluído ou cancelado.");
        }

        List<EstoqueUnidade> lotesFefo = estoqueRepository.findEstoqueDisponivelFefo(
                agendamento.getUnidadeId(),
                agendamento.getImunizanteId()
        );

        if (lotesFefo.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não há estoque disponível para este imunizante nesta unidade.");
        }

        EstoqueUnidade estoqueEscolhido = lotesFefo.get(0);

        if (estoqueEscolhido.getQuantidadeDisponivel() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estoque esgotado para o lote prioritário.");
        }

        // Dá baixa no estoque (FEFO)
        estoqueEscolhido.setQuantidadeDisponivel(estoqueEscolhido.getQuantidadeDisponivel() - 1);
        estoqueRepository.save(estoqueEscolhido);

        // Regista a aplicação
        Aplicacao aplicacao = new Aplicacao();
        aplicacao.setAgendamentoId(agendamento.getId());
        aplicacao.setEstoqueUnidadeId(estoqueEscolhido.getId());

        return aplicacaoRepository.save(aplicacao);
    }
}