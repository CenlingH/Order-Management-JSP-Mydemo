package com.drill.project.trading.jsppp.controller;

import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "OrderUpdateServlet", value = "/order/update")
public class OrderUpdateServlet extends HttpServlet {

    private UserService userService;
    private OrderService orderService;

    @Override
    public void init() throws ServletException {
        //TODO
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //TODO
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //TODO
    }
}
