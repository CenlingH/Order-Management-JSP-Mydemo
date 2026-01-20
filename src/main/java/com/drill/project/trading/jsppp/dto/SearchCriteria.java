package com.drill.project.trading.jsppp.dto;

import com.drill.project.trading.jsppp.constant.OrderStatus;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@ToString
public class SearchCriteria {
    private int pageNumber;
    private int pageSize;
    private String orderIdLike;
    private OrderStatus status;

    public SearchCriteria() {
        this.pageNumber = 1;
        this.pageSize = 10;
    }

}