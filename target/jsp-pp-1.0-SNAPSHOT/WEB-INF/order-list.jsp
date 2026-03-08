<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.*" %>
<%@ include file="header.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Listing</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f4f4f4;
        }

        h2 {
            color: #333;
            text-align: center;
            padding: 20px 0;
        }

        form label {
            margin-right: 10px;
        }

        form input[type="text"], form select {
            margin-bottom: 10px;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
            font-size: 16px;
        }

        form {
            margin-bottom: 20px;
        }

        .pagination a{
            margin-right:8px;
        }
    </style>

</head>

<body>

<div class="container">

    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Order Listing</h2>
        <a href="create" class="btn btn-success">Create New Order</a>
    </div>


    <!-- Filter Form -->
    <form action="" method="get">

        <label for="search">Order ID:</label>
        <input type="text"
               id="search"
               name="search"
               placeholder="Search..."
               value="${param.search}"
               class="form-control"/>


        <label for="status">Order Status:</label>
        <select id="status" name="status" class="form-control">

            <option value="">All Statuses</option>

            <c:forEach var="status" items="${requestScope.statusOptions}">
                <option value="${status.dbValue}"
                        <c:if test="${status.dbValue == param.status}">
                            selected
                        </c:if>>
                        ${status.value}
                </option>
            </c:forEach>

        </select>


        <label for="pageSize">Page Size:</label>
        <select id="pageSize" name="pageSize" class="form-control">

            <c:forEach var="size" items="${requestScope.pageSizes}">
                <option value="${size}"
                        <c:if test="${size == param.pageSize}">
                            selected
                        </c:if>>
                        ${size}
                </option>
            </c:forEach>

        </select>


        <button type="submit" class="btn btn-primary">Filter</button>

    </form>


    <!-- Orders Table -->

    <table class="table table-striped table-bordered">

        <thead class="thead-light">
        <tr>
            <th>Order ID</th>
            <th>Status</th>
            <th>Quantity</th>
            <th>Side</th>
            <th>Price</th>
            <th>Instrument Name</th>
            <th>Settle Date</th>
            <th>System Creation Time</th>
        </tr>
        </thead>

        <tbody>

        <c:forEach var="order" items="${orders}">
            <tr>

                <td>${order.orderId}</td>
                <td>${order.status}</td>
                <td>${order.quantity}</td>
                <td>${order.side}</td>
                <td>${order.price}</td>
                <td>${order.instrumentName}</td>
                <td>${order.settleDate}</td>
                <td>${order.systemCreationTime}</td>

            </tr>
        </c:forEach>

        </tbody>

    </table>


    <!-- Pagination -->

    <div class="pagination">

        <c:forEach var="i" begin="1" end="${totalPages}">
            <a href="?page=${i}&search=${param.search}&status=${param.status}&pageSize=${param.pageSize}">
                    ${i}
            </a>
        </c:forEach>

    </div>


</div>

</body>
</html>