<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Inventory Management</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f5f7fa;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 1000px;
            margin: 40px auto;
            background: white;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        h2, h3 {
            text-align: center;
            color: #333;
        }

        .alert {
            color: #d9534f;
            background: #fdecea;
            border: 1px solid #f5c2c0;
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
        }

        .form-row {
            display: flex;
            gap: 20px;
            margin-bottom: 15px;
        }

        .form-group {
            flex: 1;
            display: flex;
            flex-direction: column;
        }

        label {
            font-weight: bold;
            margin-bottom: 5px;
            color: #333;
        }

        input[type="text"],
        input[type="date"],
        input[type="number"],
        select {
            padding: 8px 10px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
            width: 100%;
        }

        .btn-container {
            text-align: center;
            margin-top: 25px;
        }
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
        input[type="submit"] {
            background-color: #007bff;
            color: white;
            padding: 6px 20px;
            border: none;
            border-radius: 5px;
            font-size: 14px;
            cursor: pointer;
            transition: 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #0056b3;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 40px;
            font-size: 14px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:nth-child(even) {
            background: #f2f2f2;
        }

        a {
            text-decoration: none;
            color: #007bff;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Inventory Management</h2>

    <!-- Expired Medicines Alert -->
    <c:if test="${not empty expiredList}">
        <div class="alert">
            <h3>Expired Medicines</h3>
            <ul>
                <c:forEach var="item" items="${expiredList}">
                    <li>${item.medicine.name} (Batch: ${item.batchnumber}) expired on ${item.expiryDate}</li>
                </c:forEach>
            </ul>
        </div>
    </c:if>

    <!-- Inventory Form -->
    <form id="inventoryForm" action="${pageContext.request.contextPath}/inventory/save" method="post">
        <div class="form-row">
            <div class="form-group">
                <label>Branch:</label>
                <select name="branch.branchId">
                    <c:choose>
                        <c:when test="${empty branches}">
                            <option value="">None</option>
                        </c:when>
                        <c:otherwise>
                            <option value="">-- Select Branch --</option>
                            <c:forEach var="branch" items="${branches}">
                                <option value="${branch.branchId}">${branch.name}</option>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </select>
            </div>

            <div class="form-group">
                <label>Medicine:</label>
                <select name="medicine.medicine_id">
                    <c:choose>
                        <c:when test="${empty medicines}">
                            <option value="">None</option>
                        </c:when>
                        <c:otherwise>
                            <option value="">-- Select Medicine --</option>
                            <c:forEach var="med" items="${medicines}">
                                <option value="${med.medicine_id}">${med.name}</option>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </select>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Batch Number:</label>
                <input type="text" name="batchnumber" />
            </div>

            <div class="form-group">
                <label>Expiry Date:</label>
                <input type="date" name="expiryDate" />
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Quantity:</label>
                <input type="number" name="quantity" />
            </div>

            <div class="form-group">
                <label>Record Level:</label>
                <input type="number" name="record_Level" />
            </div>
        </div>

        <div class="btn-container">
            <input type="submit" value="Save" />
        </div>
    </form>
	<a href="/pharmacy" class="back-home"> Back to Home</a>

    <h3>Inventory Records</h3>
    <table>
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
            <tr>
                <td>${inv.inventory_id}</td>
                <td><c:out value="${inv.branch.name}" default="None"/></td>
                <td><c:out value="${inv.medicine.name}" default="None"/></td>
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
</div>

<!-- ✅ Optional Client-side Validation Script -->
<script>
document.getElementById("inventoryForm").addEventListener("submit", function(e) {
    const branch = document.querySelector("[name='branch.branchId']").value.trim();
    const medicine = document.querySelector("[name='medicine.medicine_id']").value.trim();
    const batch = document.querySelector("[name='batchnumber']").value.trim();
    const expiry = document.querySelector("[name='expiryDate']").value.trim();
    const quantity = document.querySelector("[name='quantity']").value.trim();
    const record = document.querySelector("[name='record_Level']").value.trim();

    if (!branch || !medicine || !batch || !expiry || !quantity || !record) {
        alert(" All fields are required!");
        e.preventDefault();
    }
});
</script>

</body>
</html>
