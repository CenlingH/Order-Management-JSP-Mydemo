package com.drill.project.trading.jsppp.controller;

import com.drill.project.trading.jsppp.constant.AvailableCurrency;
import com.drill.project.trading.jsppp.constant.AvailableInstrument;
import com.drill.project.trading.jsppp.constant.OrderStatus;
import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dao.impl.OrderDaoImpl;
import com.drill.project.trading.jsppp.dao.impl.UserDaoImpl;
import com.drill.project.trading.jsppp.dto.OrderCreateDto;
import com.drill.project.trading.jsppp.dto.OrderDetailDto;
import com.drill.project.trading.jsppp.dto.UserDto;
import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.service.UserService;
import com.drill.project.trading.jsppp.service.impl.OrderServiceImpl;
import com.drill.project.trading.jsppp.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(name = "OrderUpdateServlet", value = "/order/update")
public class OrderUpdateServlet extends HttpServlet {

    private UserService userService;
    private OrderService orderService;

    @Override
    public void init() throws ServletException {

        OrderDao orderDao = new OrderDaoImpl();
        UserDao userDao = new UserDaoImpl();

        this.userService = new UserServiceImpl(userDao);
        this.orderService = new OrderServiceImpl(orderDao, userDao);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1 get orderId from URL
        String orderId = request.getParameter("orderId");

        // 2 get logged-in user
        HttpSession session = request.getSession();
        UserDto user = (UserDto) session.getAttribute("user");

        // 3 query order
        OrderDetailDto order = orderService.getOrderById(orderId, user.getUserId());

        // 4 prepare dropdown data
        List<String> currencies = Arrays.stream(AvailableCurrency.values())
                .map(AvailableCurrency::getValue)
                .collect(Collectors.toList());

        List<String> instruments = Arrays.stream(AvailableInstrument.values())
                .map(AvailableInstrument::getValue)
                .collect(Collectors.toList());

        List<OrderStatus> statusOptions = Arrays.asList(OrderStatus.values());

        // 5 pass data to JSP
        request.setAttribute("order", order);
        request.setAttribute("currencies", currencies);
        request.setAttribute("instruments", instruments);
        request.setAttribute("statusOptions", statusOptions);

        // 6 render update page
        request.getRequestDispatcher("/WEB-INF/order-update.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1 get orderId
        String orderId = request.getParameter("orderId");

        // 2 get logged-in user
        HttpSession session = request.getSession();
        UserDto user = (UserDto) session.getAttribute("user");

        // 3 build updated order DTO
        OrderCreateDto updatedOrder = OrderCreateDto.builder()
                .orderId(orderId)
                .clOrderId(request.getParameter("clOrderId"))
                .orderStatus(request.getParameter("orderStatus"))
                .orderQuantity(request.getParameter("quantity"))
                .side(request.getParameter("side"))
                .orderType(request.getParameter("orderType"))
                .price(request.getParameter("price"))
                .priceType(request.getParameter("priceType"))
                .currency(request.getParameter("currency"))
                .instrumentName(request.getParameter("instrument"))
                .settleType(request.getParameter("settleType"))
                .settleDate(request.getParameter("settleDate"))
                .interestedParty(request.getParameter("interestedParty"))
                .userId(user.getUserId())
                .build();

        // 4 update order
        boolean success = orderService.updateOrder(orderId, updatedOrder, user.getUserId());

        if (!success) {
            response.sendRedirect("error");
            return;
        }

        // 5 redirect to order detail page
        response.sendRedirect("view?orderId=" + orderId);
    }
}