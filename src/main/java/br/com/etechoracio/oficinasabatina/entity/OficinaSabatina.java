package br.com.etechoracio.oficinasabatina.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "oficina_sabatina")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OficinaSabatina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_oficina")
    private String nomeOficina;

    @Column(name = "tutor")
    private String tutor;

    @Column(name = "sala")
    private String sala;

    @Column(name = "vagas_maximas")
    private Integer vagasMaximas;

    @Column(name = "total_inscritos")
    private Integer totalInscritos = 0;

    @Column(name = "lotada")
    private Boolean lotada = false;
}
