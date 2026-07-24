package org.examen02.todo.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TodoEnrichedDto {
    private Integer id;
    private Integer userId;
    private String username;
    private String name;
    private String title;
    private Boolean completed;
}
