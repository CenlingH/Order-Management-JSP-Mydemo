package com.drill.project.trading.jsppp.service.impl;

import com.drill.project.trading.jsppp.constant.*;
import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dto.*;
import com.drill.project.trading.jsppp.entity.Order;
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

        JDBCUtils jdbcUtils = new JDBCUtils();

        try {

            Order order = Order.builder()
                    .orderId(createDto.getOrderId())
                    .clOrderId(createDto.getClOrderId())
                    .orderStatus(OrderStatus.getFromValue(createDto.getOrderStatus()).getDbValue())
                    .orderQuantity(createDto.getOrderQuantity())
                    .side(Side.getFromValue(createDto.getSide()).getDbValue())
                    .orderType(OrderType.getFromValue(createDto.getOrderType()).getDbValue())
                    .price(createDto.getPrice())
                    .priceType(PriceType.getFromValue(createDto.getPriceType()).getDbValue())
                    .currency(createDto.getCurrency())
                    .instrumentName(createDto.getInstrumentName())
                    .settleType(SettleType.getFromValue(createDto.getSettleType()).getDbValue())
                    .settleDate(createDto.getSettleDate())
                    .tradeDate(createDto.getSettleDate())
                    .creationTime(ZonedDateTime.now(ZoneOffset.UTC))
                    .interestedParty(createDto.getInterestedParty())
                    .userId(createDto.getUserId())
                    .build();

            return orderDao.createOrder(jdbcUtils, order);

        } finally {
            jdbcUtils.close();
        }
    }

    @Override
    public OrderDetailDto getOrderById(String id, Integer userId) {

        JDBCUtils jdbcUtils = new JDBCUtils();

        try {

            Order order = orderDao.getOrderById(jdbcUtils, id);

            if (order == null) {
                return null;
            }

            User user = userDao.getUserById(jdbcUtils, order.getUserId());

            return OrderDetailDto.builder()
                    .orderId(order.getOrderId())
                    .clOrderId(order.getClOrderId())
                    .orderStatus(OrderStatus.getFromDbValue(order.getOrderStatus()).getValue())
                    .orderQuantity(order.getOrderQuantity())
                    .side(Side.getFromDbValue(order.getSide()).getValue())
                    .orderType(OrderType.getFromDbValue(order.getOrderType()).getValue())
                    .price(order.getPrice())
                    .priceType(PriceType.getFromDbValue(order.getPriceType()).getValue())
                    .currency(order.getCurrency())
                    .instrumentName(order.getInstrumentName())
                    .settleType(SettleType.getFromDBValue(order.getSettleType()).getValue())
                    .settleDate(order.getSettleDate())
                    .interestedParty(order.getInterestedParty())
                    .creationTime(order.getCreationTime())
                    .user(UserDto.builder()
                            .userId(user.getUserId())
                            .firstName(user.getFirstName())
                            .lastName(user.getLastName())
                            .email(user.getEmail())
                            .build())
                    .build();

        } finally {
            jdbcUtils.close();
        }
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

        JDBCUtils jdbcUtils = new JDBCUtils();

        try {

            Order order = Order.builder()
                    .orderId(id)
                    .clOrderId(updatedDto.getClOrderId())
                    .orderStatus(OrderStatus.getFromValue(updatedDto.getOrderStatus()).getDbValue())
                    .orderQuantity(updatedDto.getOrderQuantity())
                    .side(Side.getFromValue(updatedDto.getSide()).getDbValue())
                    .orderType(OrderType.getFromValue(updatedDto.getOrderType()).getDbValue())
                    .price(updatedDto.getPrice())
                    .priceType(PriceType.getFromValue(updatedDto.getPriceType()).getDbValue())
                    .currency(updatedDto.getCurrency())
                    .instrumentName(updatedDto.getInstrumentName())
                    .settleType(SettleType.getFromValue(updatedDto.getSettleType()).getDbValue())
                    .settleDate(updatedDto.getSettleDate())
                    .tradeDate(updatedDto.getSettleDate())
                    .interestedParty(updatedDto.getInterestedParty())
                    .userId(userId)
                    .build();

            String updatedId = orderDao.updateOrder(jdbcUtils, id, order);

            return updatedId != null && !updatedId.isEmpty();

        } finally {
            jdbcUtils.close();
        }
    }

    @Override
    public boolean deleteOrder(String id, Integer userId) {

        JDBCUtils jdbcUtils = new JDBCUtils();

        try {

            String deletedId = orderDao.deleteOrder(jdbcUtils, id);

            return deletedId != null && !deletedId.isEmpty();

        } finally {
            jdbcUtils.close();
        }
    }

    @Override
    public OrderSearchDto findOrders(SearchCriteria searchCriteria, Integer userId) {

        JDBCUtils jdbcUtils = new JDBCUtils();

        try {

            List<Order> orders = orderDao.findOrders(jdbcUtils, searchCriteria, userId);

            List<OrderListDto> orderDtos = orders.stream()
                    .map(this::convertOrderToListDto)
                    .collect(Collectors.toList());

            int total = orderDao.countOrders(jdbcUtils, searchCriteria, userId);

            return OrderSearchDto.builder()
                    .orders(orderDtos)
                    .totalFound(total)
                    .build();

        } finally {
            jdbcUtils.close();
        }
    }
}