package br.com.imunizarecife.api.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "imunizante")
public class Imunizante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_vacina")
    private String nomeVacina;

    @Column(name = "fabricante")
    private String fabricante;
}