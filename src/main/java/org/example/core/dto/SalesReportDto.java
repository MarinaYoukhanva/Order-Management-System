package org.example.core.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalesReportDto {
    private LocalDateTime fromDate;
    private LocalDateTime toDate;

    private Integer totalOrders;
    private Long totalItems;
    private Double totalPrice;
}
