package com.drill.project.trading.jsppp.controller;

import com.drill.project.trading.jsppp.constant.OrderStatus;
import com.drill.project.trading.jsppp.dao.OrderDao;
import com.drill.project.trading.jsppp.dao.UserDao;
import com.drill.project.trading.jsppp.dao.impl.OrderDaoImpl;
import com.drill.project.trading.jsppp.dao.impl.UserDaoImpl;
import com.drill.project.trading.jsppp.dto.OrderListDto;
import com.drill.project.trading.jsppp.dto.OrderSearchDto;
import com.drill.project.trading.jsppp.dto.SearchCriteria;
import com.drill.project.trading.jsppp.dto.UserDto;
import com.drill.project.trading.jsppp.service.OrderService;
import com.drill.project.trading.jsppp.service.impl.OrderServiceImpl;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet(name = "OrderListServlet", value = "/order/list")
public class OrderListServlet extends HttpServlet {

    private OrderService orderService;

    public OrderListServlet() {
    }

    @Override
    public void init() throws ServletException {

        OrderDao orderDao = new OrderDaoImpl();
        UserDao userDao = new UserDaoImpl();

        this.orderService = new OrderServiceImpl(orderDao, userDao);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1 get request parameters
        String search = request.getParameter("search");
        String status = request.getParameter("status");
        String pageSizeStr = request.getParameter("pageSize");
        String pageStr = request.getParameter("page");

        // 2 build search criteria
        SearchCriteria criteria = new SearchCriteria();

        if (search != null && !search.isEmpty()) {
            criteria.setOrderIdLike(search);
        }

        if (status != null && !status.isEmpty()) {
            criteria.setStatus(OrderStatus.getFromDbValue(Integer.parseInt(status)));
        }

        if (pageSizeStr != null && !pageSizeStr.isEmpty()) {
            criteria.setPageSize(Integer.parseInt(pageSizeStr));
        }

        if (pageStr != null && !pageStr.isEmpty()) {
            criteria.setPageNumber(Integer.parseInt(pageStr));
        }

        // 3 get logged-in user
        HttpSession session = request.getSession();
        UserDto user = (UserDto) session.getAttribute("user");

        // 4 query orders
        OrderSearchDto result = orderService.findOrders(criteria, user.getUserId());

        List<OrderListDto> orders = result.getOrders();
        Integer totalFound = result.getTotalFound();

        // 5 calculate total pages
        int pageSize = criteria.getPageSize();
        int totalPages = (int) Math.ceil((double) totalFound / pageSize);

        // 6 set attributes for JSP
        request.setAttribute("orders", orders);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("statusOptions", OrderStatus.values());
        request.setAttribute("pageSizes", Arrays.asList(5, 10, 20, 50));

        // 7 forward to JSP
        request.getRequestDispatcher("/WEB-INF/order-list.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}