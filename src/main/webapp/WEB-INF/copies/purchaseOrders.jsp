<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Purchase Orders</title></head>
<body>
<h2>Purchase Order Form</h2>

<form:form modelAttribute="purchaseOrder" action="purchaseOrders/save" method="post">
    <form:hidden path="po_id"/>

    Branch: 
    <form:select path="branch.branch_id">
        <form:options items="${branches}" itemValue="branch_id" itemLabel="name"/>
    </form:select><br/>

    Supplier: 
    <form:select path="supplier.supplier_id">
        <form:options items="${suppliers}" itemValue="supplier_id" itemLabel="name"/>
    </form:select><br/>

    Order Date: <form:input path="order_date" type="date"/><br/>
    Expected Delivery: <form:input path="expected_delivery"/><br/>
    Status: <form:input path="status"/><br/>

    <input type="submit" value="Save"/>
</form:form>

<h3>Purchase Orders List</h3>
<table border="1">
    <tr>
        <th>ID</th><th>Branch</th><th>Supplier</th>
        <th>Order Date</th><th>Expected Delivery</th><th>Status</th><th>Action</th>
    </tr>
    <c:forEach items="${purchaseOrders}" var="po">
        <tr>
            <td>${po.po_id}</td>
            <td>${po.branch.name}</td>
            <td>${po.supplier.name}</td>
            <td>${po.order_date}</td>
            <td>${po.expected_delivery}</td>
            <td>${po.status}</td>
            <td>
                <a href="purchaseOrders/edit/${po.po_id}">Edit</a> | 
                <a href="purchaseOrders/delete/${po.po_id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
