package org.examen03.customers.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDetailDto {
    private String isbn;
    private String title;
    private BigDecimal price;
    private String authorName;
    private Integer quantity;
}
