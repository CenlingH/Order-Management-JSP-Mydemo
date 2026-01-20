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
  </style>
</head>
<body>

<div class="container">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Order Listing</h2>
    <a href="create" class="btn btn-success">Create New Order</a>
  </div>
  <form action="" method="get">
    <label for="search">Order ID:</label>
    <input type="text" id="search" name="search" placeholder="Search..." value="${param.search}" class="form-control"/>

    <label for="status">Order Status:</label>
    <select id="status" name="status" class="form-control">
      <option value="">All Statuses</option>
      <c:forEach var="status" items="${requestScope.statusOptions}">
        <option value="${status}" <c:if test="${status == param.status}">selected</c:if>>${status}</option>
      </c:forEach>
    </select>

    <label for="pageSize">Page Size:</label>
    <select id="pageSize" name="pageSize" class="form-control">
      <c:forEach var="size" items="${requestScope.pageSizes}">
        <option value="${size}" <c:if test="${size == param.pageSize}">selected</c:if>>${size}</option>
      </c:forEach>
    </select>

    <button type="submit" class="btn btn-primary">Filter</button>
  </form>

  <!-- Bootstrap Table -->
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
    <!-- TODO: Create Rows for all Orders -->
    </tbody>
  </table>

  <!-- Pagination with Bootstrap Buttons -->
  <div class="pagination">
      <!-- TODO: Render Page Num Buttons -->
  </div>
</div>




</body>
</html>
