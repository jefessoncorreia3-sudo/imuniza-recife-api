package br.com.imunizarecife.api.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "agendamento")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id")
    private Long usuarioId;

    @Column(name = "unidade_id")
    private Long unidadeId;

    @Column(name = "imunizante_id")
    private Long imunizanteId;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    @Column(name = "status")
    private String status;

    @Column(name = "qr_code_hash")
    private String qrCodeHash;
}