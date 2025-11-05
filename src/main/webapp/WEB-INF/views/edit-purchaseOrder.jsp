<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Edit Purchase Order</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f5f7fa;
            margin: 0;
            padding: 20px;
        }
        h2 { color: #333; }
        label { display: inline-block; width: 150px; }
        input[type="submit"] {
            background: #007bff;
            color: white;
            border: none;
            padding: 8px 20px;
            border-radius: 4px;
            cursor: pointer;
        }
        input[type="submit"]:hover { background: #0056b3; }
    </style>
</head>
<body>

<h2>Edit Purchase Order</h2>

<form:form modelAttribute="purchaseOrder" action="${pageContext.request.contextPath}/purchaseOrders/update" method="post">
    <form:hidden path="po_id"/>

    <label>Branch:</label>
    <form:select path="branch.branchId">
        <form:option value="">-- Select Branch --</form:option>
        <form:options items="${branches}" itemValue="branchId" itemLabel="name"/>
    </form:select><br/><br/>

    <label>Supplier:</label>
    <form:select path="supplier.supplier_id">
        <form:option value="">-- Select Supplier --</form:option>
        <form:options items="${suppliers}" itemValue="supplier_id" itemLabel="name"/>
    </form:select><br/><br/>

    <label>Order Date:</label>
    <form:input path="order_date" type="date"/><br/><br/>

    <label>Expected Delivery:</label>
    <form:input path="expected_delivery" type="date"/><br/><br/>

    <label>Status:</label>
    <form:input path="status"/><br/><br/>

    <input type="submit" value="Update Purchase Order"/>
</form:form>

<br/>
<a href="${pageContext.request.contextPath}/purchaseOrders">Back to List</a>

</body>
</html>
