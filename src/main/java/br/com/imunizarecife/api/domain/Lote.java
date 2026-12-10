package br.com.imunizarecife.api.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "lote")
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_lote", nullable = false)
    private String numeroLote;

    @Column(name = "data_validade", nullable = false)
    private LocalDate dataValidade; // Essencial para a lógica FEFO

    @ManyToOne
    @JoinColumn(name = "imunizante_id", nullable = false)
    private Imunizante imunizante;
}