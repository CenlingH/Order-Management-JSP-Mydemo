package com.drill.project.trading.jsppp.controller;

import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dao.impl.OrderDaoImpl;
import com.drill.project.trading.jsppp.dao.impl.UserDaoImpl;
import com.drill.project.trading.jsppp.dto.UserDto;
import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.service.impl.OrderServiceImpl;
import lombok.extern.slf4j.Slf4j;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "OrderDeleteServlet", value = "/order/delete")
@Slf4j
public class OrderDeleteServlet extends HttpServlet {

    private OrderService orderService;

    @Override
    public void init() throws ServletException {

        OrderDao orderDao = new OrderDaoImpl();
        UserDao userDao = new UserDaoImpl();

        this.orderService = new OrderServiceImpl(orderDao, userDao);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1 get orderId
        String orderId = request.getParameter("orderId");

        // 2 get logged-in user
        HttpSession session = request.getSession();
        UserDto user = (UserDto) session.getAttribute("user");

        // 3 delete order
        boolean success = orderService.deleteOrder(orderId, user.getUserId());

        if (!success) {

            log.error("Delete order {} failed", orderId);
            response.sendRedirect("error");
            return;
        }

        // 4 redirect back to order list
        response.sendRedirect("list");
    }
}