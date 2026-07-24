package org.examen03.customers.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetailDto {
    private Long orderId;
    private String customerName;
    private String customerEmail;
    private LocalDateTime placedon;
    private Integer total;
    private List<BookDetailDto> books;
}
