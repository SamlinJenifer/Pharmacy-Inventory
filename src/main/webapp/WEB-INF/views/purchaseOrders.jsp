<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Purchase Orders</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f5f7fa;
            margin: 0;
            padding: 20px;
        }

        h2, h3 {
            color: #333;
            text-align: center;
        }

        /* ✅ Centered form with consistent spacing */
        form {
            background: #fff;
            padding: 25px 40px;
            margin: 30px auto;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            width: 450px;
        }

        form label {
            display: inline-block;
            width: 150px; /* Equal label width for alignment */
            font-weight: bold;
            margin-bottom: 8px;
            vertical-align: middle;
        }

        form input[type="text"],
        form input[type="date"],
        form select {
            width: 230px;
            padding: 7px;
            border: 1px solid #ccc;
            border-radius: 4px;
            vertical-align: middle;
        }

        form input[type="submit"] {
            display: block;
            margin: 20px auto 0 auto;
            background: #007bff;
            color: white;
            border: none;
            padding: 10px 30px;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }

        form input[type="submit"]:hover {
            background: #0056b3;
        }

        /* Centered Back to Home link */
        .back-home {
            display: block;
            text-align: center;
            margin: 10px auto 30px auto;
            color: #3498db;
            font-weight: bold;
            text-decoration: none;
            font-size: 16px;
        }

        .back-home:hover {
            color: #1d6fa5;
            text-decoration: underline;
        }

        /* Table Styling */
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
            background: #fff;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            border-radius: 6px;
            overflow: hidden;
        }

        th, td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: center;
        }

        th {
            background: #007bff;
            color: white;
            text-transform: uppercase;
        }

        tr:nth-child(even) {
            background: #f2f2f2;
        }

        /* Highlight empty fields */
        .error-field {
            border-color: #e74c3c !important;
            background-color: #fdecea;
        }
    </style>
</head>
<body>

<h2>Purchase Order Form</h2>

<form:form id="poForm" modelAttribute="purchaseOrder" action="purchaseOrders/save" method="post">
    <form:hidden path="po_id"/>

    <div>
        <label>Branch:</label>
        <c:choose>
            <c:when test="${empty branches}">
                <select disabled><option>None</option></select>
            </c:when>
            <c:otherwise>
                <form:select path="branch.branchId">
                    <form:option value="">-- Select Branch --</form:option>
                    <form:options items="${branches}" itemValue="branchId" itemLabel="name"/>
                </form:select>
            </c:otherwise>
        </c:choose>
    </div>
    <br/>

    <div>
        <label>Supplier:</label>
        <c:choose>
            <c:when test="${empty suppliers}">
                <select disabled><option>None</option></select>
            </c:when>
            <c:otherwise>
                <form:select path="supplier.supplier_id">
                    <form:option value="">-- Select Supplier --</form:option>
                    <form:options items="${suppliers}" itemValue="supplier_id" itemLabel="name"/>
                </form:select>
            </c:otherwise>
        </c:choose>
    </div>
    <br/>

    <div>
        <label>Order Date:</label>
        <form:input path="order_date" type="date"/>
    </div>
    <br/>

    <div>
        <label>Expected Delivery:</label>
        <form:input path="expected_delivery" type="date"/>
    </div>
    <br/>

    <div>
        <label>Status:</label>
        <form:input path="status"/>
    </div>
    <br/>

    <input type="submit" value="Save"/>
</form:form>

<!-- ✅ Centered Back to Home link -->
<a href="/pharmacy" class="back-home"> Back to Home</a>

<h3>Purchase Orders List</h3>
<table>
    <tr>
        <th>ID</th>
        <th>Branch</th>
        <th>Supplier</th>
        <th>Order Date</th>
        <th>Expected Delivery</th>
        <th>Status</th>
        <th>Action</th>
    </tr>
    <c:forEach items="${purchaseOrders}" var="po">
        <tr>
            <td>${po.po_id}</td>
            <td><c:out value="${po.branch.name}" default="None"/></td>
            <td><c:out value="${po.supplier.name}" default="None"/></td>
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

<!-- ✅ Client-side Validation Script -->
<script>
document.getElementById("poForm").addEventListener("submit", function(e) {
    const inputs = document.querySelectorAll("#poForm input[type='text'], #poForm input[type='date'], #poForm select");
    let emptyFound = false;

    // Remove previous highlights
    inputs.forEach(el => el.classList.remove("error-field"));

    // Check for empty or unselected fields
    inputs.forEach(el => {
        if (!el.value.trim()) {
            el.classList.add("error-field");
            emptyFound = true;
        }
    });

    if (emptyFound) {
        alert("All fields are required!");
        e.preventDefault(); // stop form submission
    }
});
</script>

</body>
</html>
