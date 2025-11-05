<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Edit Inventory</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 900px;
            margin: 40px auto;
            background: white;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
        }

        .form-row {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
            gap: 20px;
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
            margin-top: 30px;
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

        a {
            margin-left: 15px;
            text-decoration: none;
            color: #666;
        }

        a:hover {
            color: #000;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Edit Inventory Record</h2>

        <form action="${pageContext.request.contextPath}/inventory/update" method="post">
            <input type="hidden" name="inventory_id" value="${inventory.inventory_id}" />

            <div class="form-row">
                <div class="form-group">
                    <label>Branch:</label>
                    <select name="branch.branchId">
                        <c:forEach var="branch" items="${branches}">
                            <option value="${branch.branchId}" 
                                <c:if test="${inventory.branch != null && branch.branchId == inventory.branch.branchId}">selected</c:if>>
                                ${branch.name}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="form-group">
                    <label>Medicine:</label>
                    <select name="medicine.medicine_id">
                        <c:forEach var="med" items="${medicines}">
                            <option value="${med.medicine_id}" 
                                <c:if test="${inventory.medicine != null && med.medicine_id == inventory.medicine.medicine_id}">selected</c:if>>
                                ${med.name}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Batch Number:</label>
                    <input type="text" name="batchnumber" value="${inventory.batchnumber}" />
                </div>

                <div class="form-group">
                    <label>Expiry Date:</label>
                    <input type="date" name="expiryDate" value="${inventory.expiryDate}" />
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Quantity:</label>
                    <input type="number" name="quantity" value="${inventory.quantity}" />
                </div>

                <div class="form-group">
                    <label>Record Level:</label>
                    <input type="number" name="record_Level" value="${inventory.record_Level}" />
                </div>
            </div>

            <div class="btn-container">
                <input type="submit" value="Update" />
                <a href="${pageContext.request.contextPath}/inventory">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>
