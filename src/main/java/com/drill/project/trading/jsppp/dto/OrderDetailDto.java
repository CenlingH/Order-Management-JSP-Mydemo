package com.drill.project.trading.jsppp.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.ZonedDateTime;

@Builder
@Getter
@ToString
public class OrderDetailDto {

    private String orderId;

    private String clOrderId;

    private String orderStatus;

    private String orderQuantity;

    private String side;

    private String orderType;

    private String price;

    private String priceType;

    private String currency;

    private String instrumentName;

    private String settleType;

    private String settleDate;

    private String tradeDate;

    private ZonedDateTime creationTime;

    private String interestedParty;

    private UserDto user; //TODO: thinking whether should we need to return UserDto or simply userId
}