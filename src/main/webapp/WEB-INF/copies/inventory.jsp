<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Inventory Management</title>
</head>
<body>
    <h2>Inventory List</h2>

    <!-- Expired Medicines Alert -->
    <c:if test="${not empty expiredList}">
        <div style="color:red; font-weight:bold;">
            <h3>⚠️ Expired Medicines</h3>
            <ul>
                <c:forEach var="item" items="${expiredList}">
                    <li>
                        ${item.medicine.name} (Batch: ${item.batchnumber})
                        expired on ${item.expiryDate}
                    </li>
                </c:forEach>
            </ul>
        </div>
    </c:if>

    <!-- Inventory Form -->
    <form action="${pageContext.request.contextPath}/inventory/save" method="post">
        Branch:
        <select name="branch.branch_id">
            <c:forEach var="branch" items="${branches}">
                <option value="${branch.branch_id}">${branch.name}</option>
            </c:forEach>
        </select><br/>

        Medicine:
        <select name="medicine.medicine_id">
            <c:forEach var="med" items="${medicines}">
                <option value="${med.medicine_id}">${med.name}</option>
            </c:forEach>
        </select><br/>

        Batch Number: <input type="text" name="batchnumber"/><br/>
        Expiry Date: <input type="date" name="expiryDate"/><br/>
        Quantity: <input type="number" name="quantity"/><br/>
        Record Level: <input type="number" name="record_Level"/><br/>

        <input type="submit" value="Save"/>
    </form>

    <h3>Inventory Records</h3>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Branch</th>
            <th>Medicine</th>
            <th>Batch</th>
            <th>Expiry</th>
            <th>Quantity</th>
            <th>Record Level</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="inv" items="${inventoryList}">
            <tr <c:if test="${inv.expiryDate lt now}"> style="background-color:#ffcccc;" </c:if>>
                <td>${inv.inventory_id}</td>
                <td>${inv.branch.name}</td>
                <td>${inv.medicine.name}</td>
                <td>${inv.batchnumber}</td>
                <td>${inv.expiryDate}</td>
                <td>${inv.quantity}</td>
                <td>${inv.record_Level}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/inventory/edit/${inv.inventory_id}">Edit</a> |
                    <a href="${pageContext.request.contextPath}/inventory/delete/${inv.inventory_id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>
