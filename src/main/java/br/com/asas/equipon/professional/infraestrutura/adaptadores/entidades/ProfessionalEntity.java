package br.com.asas.equipon.professional.infraestrutura.adaptadores.entidades;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "professional")
@NoArgsConstructor
public class ProfessionalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID codigo;
    private String nome;
    private String responsavel;

    @Column(name = "tipo_documento")
    private int tipoDocumento;

    @Column(name = "numero_documento")
    private String numeroDocumento;
    private LocalDateTime cadastro;

    @Column(name = "ultima_atualizacao")
    private LocalDateTime ultimaAtualizacao;
}
