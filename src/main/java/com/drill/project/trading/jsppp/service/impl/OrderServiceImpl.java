package com.drill.project.trading.jsppp.service.impl;

import com.drill.project.trading.jsppp.constant.*;
import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dto.*;
import com.drill.project.trading.jsppp.entity.Order;
import com.drill.project.trading.jsppp.entity.Role;
import com.drill.project.trading.jsppp.entity.User;
import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.utils.JDBCUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class OrderServiceImpl implements OrderService {

    private OrderDao orderDao;
    private UserDao userDao;

    public OrderServiceImpl(OrderDao orderDao, UserDao userDao) {
        this.orderDao = orderDao;
        this.userDao = userDao;
    }

    @Override
    public String createOrder(OrderCreateDto createDto) {
        //TODO
        return null;
    }

    @Override
    public OrderDetailDto getOrderById(String id, Integer userId) {
        //TODO
        return null;
    }

    private OrderListDto convertOrderToListDto(Order order) {
        return OrderListDto.builder()
                .orderId(order.getOrderId())
                .status(OrderStatus.getFromDbValue(order.getOrderStatus()).getValue())
                .quantity(order.getOrderQuantity())
                .side(Side.getFromDbValue(order.getSide()).getValue())
                .price(order.getPrice())
                .instrumentName(order.getInstrumentName())
                .settleDate(order.getSettleDate())
                .systemCreationTime(order.getCreationTime())
                .build();
    }

    @Override
    public boolean updateOrder(String id, OrderCreateDto updatedDto, Integer userId) {
        //TODO
        return false;
    }

    @Override
    public boolean deleteOrder(String id, Integer userId) {
        //TODO
        return false;
    }

    @Override
    public OrderSearchDto findOrders(SearchCriteria searchCriteria, Integer userId) {
        //TODO
        return null;
    }
}
