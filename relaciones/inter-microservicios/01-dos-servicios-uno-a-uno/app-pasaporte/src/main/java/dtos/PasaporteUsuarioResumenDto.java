package dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PasaporteUsuarioResumenDto {
    private Integer pasaporteId;
    private String numeroPasaporte;
    private Integer usuarioId;
    private String usuarioCedula;
    private String usuarioNombre;
}
