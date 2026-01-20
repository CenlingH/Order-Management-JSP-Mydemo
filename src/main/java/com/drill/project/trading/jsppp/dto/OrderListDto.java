package com.drill.project.trading.jsppp.dto;

import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;
import java.time.ZonedDateTime;

@Builder
@Data
public class OrderListDto {
    private String orderId;
    private String status;
    private String quantity;
    private String side;
    private String price;
    private String instrumentName;
    private String settleDate;
    private ZonedDateTime systemCreationTime;
}
