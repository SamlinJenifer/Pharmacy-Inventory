<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Purchase Orders</title>
</head>
<body>
    <h2>Purchase Orders</h2>
    <a href="${pageContext.request.contextPath}/purchase-orders/new">Create New Order</a>
    <table>
        <thead>
            <tr>
                <th>Order ID</th>
                <th>Branch ID</th>
                <th>Supplier ID</th>
                <th>Order Date</th>
                <th>Expected Delivery</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="order" items="${purchaseOrders}">
                <tr>
                    <td>${order.orderId}</td>
                    <td>${order.branchId}</td>
                    <td>${order.supplierId}</td>
                    <td>${order.orderDate}</td>
                    <td>${order.expectedDelivery}</td>
                    <td>${order.status}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/purchase-orders/${order.orderId}/edit">Edit</a> |
                        <a href="${pageContext.request.contextPath}/purchase-orders/${order.orderId}/delete">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>