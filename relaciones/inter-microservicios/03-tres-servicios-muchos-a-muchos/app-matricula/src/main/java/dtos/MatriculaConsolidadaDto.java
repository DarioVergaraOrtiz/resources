package dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaConsolidadaDto {
    private Integer matriculaId;
    private LocalDate fecha;
    private EstudianteDto estudiante;
    private CursoDto curso;
}
