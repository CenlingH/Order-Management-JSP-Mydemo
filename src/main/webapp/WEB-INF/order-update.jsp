<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Order</title>
    <style>
        body {
            background-color: #f4f4f4;
        }
        .container {
            margin-top: 30px;
        }
    </style>
</head>

<body>
<div class="container">

<h2>Update Order</h2>

<form method="post">

<!-- orderId (不可修改) -->
<div class="form-group">
<label>Order ID:</label>
<input type="text" class="form-control"
       name="orderId"
       value="${order.orderId}"
       readonly/>
</div>

<!-- Client Order ID -->
<div class="form-group">
<label>Client Order ID:</label>
<input type="text"
       name="clOrderId"
       class="form-control"
       value="${order.clOrderId}"
       required/>
</div>

<!-- Status -->
<div class="form-group">
<label>Order Status:</label>
<select name="orderStatus" class="form-control">
<c:forEach var="status" items="${statusOptions}">
<option value="${status}"
<c:if test="${status == order.status}">selected</c:if>>
${status}
</option>
</c:forEach>
</select>
</div>

<!-- Quantity -->
<div class="form-group">
<label>Quantity:</label>
<input type="number"
       name="quantity"
       class="form-control"
       value="${order.quantity}"
       required/>
</div>

<!-- Side -->
<div class="form-group">
<label>Side:</label>
<select name="side" class="form-control">
<option value="Buy"
<c:if test="${order.side == 'Buy'}">selected</c:if>>Buy</option>

<option value="Sell"
<c:if test="${order.side == 'Sell'}">selected</c:if>>Sell</option>
</select>
</div>

<!-- Price -->
<div class="form-group">
<label>Price:</label>
<input type="number"
       name="price"
       class="form-control"
       value="${order.price}"
       step="0.01"
       required/>
</div>

<!-- Currency -->
<div class="form-group">
<label>Currency:</label>
<select name="currency" class="form-control">

<c:forEach var="currency" items="${currencies}">
<option value="${currency}"
<c:if test="${currency == order.currency}">selected</c:if>>
${currency}
</option>
</c:forEach>

</select>
</div>

<!-- Instrument -->
<div class="form-group">
<label>Instrument:</label>

<select name="instrument" class="form-control">

<c:forEach var="instrument" items="${instruments}">
<option value="${instrument}"
<c:if test="${instrument == order.instrumentName}">selected</c:if>>
${instrument}
</option>
</c:forEach>

</select>
</div>

<!-- Interested Party -->
<div class="form-group">
<label>Interested Party:</label>

<input type="email"
       name="interestedParty"
       class="form-control"
       value="${order.interestedParty}"
       required/>
</div>

<br>

<button type="submit" class="btn btn-primary">
Update Order
</button>

</form>

</div>
</body>
</html>