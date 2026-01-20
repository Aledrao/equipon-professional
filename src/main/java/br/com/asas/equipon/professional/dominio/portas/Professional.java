package br.com.asas.equipon.professional.dominio.portas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
@Builder
public class Professional {

    private UUID codigo;
    private String nome;
    private String responsavel;
    private int tipoDocumento;
    private String numeroDocumento;
}
