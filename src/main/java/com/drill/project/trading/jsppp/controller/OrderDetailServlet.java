package com.drill.project.trading.jsppp.controller;

import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dao.impl.OrderDaoImpl;
import com.drill.project.trading.jsppp.dao.impl.UserDaoImpl;
import com.drill.project.trading.jsppp.dto.OrderDetailDto;
import com.drill.project.trading.jsppp.dto.UserDto;
import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.service.impl.OrderServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "OrderDetailServlet", value = "/order/view")
public class OrderDetailServlet extends HttpServlet {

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

        // 1 get orderId from URL
        String orderId = request.getParameter("orderId");

        // 2 get logged-in user
        HttpSession session = request.getSession();
        UserDto user = (UserDto) session.getAttribute("user");

        // 3 query order
        OrderDetailDto order = orderService.getOrderById(orderId, user.getUserId());

        // 4 pass data to JSP
        request.setAttribute("order", order);

        // 5 render page
        request.getRequestDispatcher("/WEB-INF/order-detail.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}