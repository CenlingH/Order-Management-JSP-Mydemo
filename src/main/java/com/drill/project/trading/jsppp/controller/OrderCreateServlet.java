package com.drill.project.trading.jsppp.controller;

import com.drill.project.trading.jsppp.constant.AvailableCurrency;
import com.drill.project.trading.jsppp.constant.AvailableInstrument;
import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dao.impl.OrderDaoImpl;
import com.drill.project.trading.jsppp.dao.impl.UserDaoImpl;
import com.drill.project.trading.jsppp.dto.OrderCreateDto;
import com.drill.project.trading.jsppp.dto.UserDto;
import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.service.UserService;
import com.drill.project.trading.jsppp.service.impl.OrderServiceImpl;
import com.drill.project.trading.jsppp.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(name = "OrderCreateServlet", value = "/order/create")
public class OrderCreateServlet extends HttpServlet {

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

        List<UserDto> users = userService.getUsers();

        List<String> currencies = Arrays.stream(AvailableCurrency.values())
                .map(AvailableCurrency::getValue)
                .collect(Collectors.toList());

        List<String> instruments = Arrays.stream(AvailableInstrument.values())
                .map(AvailableInstrument::getValue)
                .collect(Collectors.toList());

        request.setAttribute("users", users);
        request.setAttribute("currencies", currencies);
        request.setAttribute("instruments", instruments);

        request.getRequestDispatcher("/WEB-INF/order-create.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session = request.getSession();
            UserDto user = (UserDto) session.getAttribute("user");

            String settleDateStr = request.getParameter("settleDate");

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MM/dd/yyyy");

            LocalDate settleDate =
                    LocalDate.parse(settleDateStr, formatter);

            OrderCreateDto newOrder = OrderCreateDto.builder()
                    .orderId(request.getParameter("orderId"))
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
                    .settleDate(settleDate.toString())
                    .interestedParty(request.getParameter("interestedParty"))
                    .userId(user.getUserId())   // 从session获取
                    .build();

            String orderId = orderService.createOrder(newOrder);

            if (orderId == null || orderId.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/order/error");
                return;
            }

            response.sendRedirect(
                    request.getContextPath() + "/order/view?orderId=" + orderId
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    request.getContextPath() + "/order/error"
            );
        }
    }
}