package com.example.oficinasabatina.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "OficinaSabatina")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OficinaSabatina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @NotBlank(message = "O nome da oficina é obrigatório")
    @Size(max = 100, message = "O nome da oficina deve ter no máximo 100 caracteres")
    @Column(name = "NomeOficina", nullable = false, length = 100)
    private String nomeOficina;

    @NotBlank(message = "O tutor é obrigatório")
    @Size(max = 100, message = "O tutor deve ter no máximo 100 caracteres")
    @Column(name = "Tutor", nullable = false, length = 100)
    private String tutor;

    @NotBlank(message = "A sala é obrigatória")
    @Size(max = 30, message = "A sala deve ter no máximo 30 caracteres")
    @Column(name = "Sala", nullable = false, length = 30)
    private String sala;

    @NotNull(message = "O número de vagas máximas é obrigatório")
    @Min(value = 1, message = "A oficina deve ter pelo menos 1 vaga")
    @Column(name = "VagasMaximas", nullable = false)
    private Integer vagasMaximas;

    @Column(name = "TotalInscritos", nullable = false)
    private Integer totalInscritos = 0;

    @Column(name = "Lotada", nullable = false)
    private Boolean lotada = false;
}
