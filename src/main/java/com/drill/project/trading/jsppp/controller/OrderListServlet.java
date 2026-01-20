package com.drill.project.trading.jsppp.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet(name = "OrderListServlet", value = "/order/list")
public class OrderListServlet extends HttpServlet {

    public OrderListServlet() {
        //TODO
    }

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
        doGet(request, response);
    }
}
