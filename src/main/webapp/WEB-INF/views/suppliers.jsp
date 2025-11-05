<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Suppliers</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 20px;
        }

        h2, h3 {
            text-align: center;
            color: #333;
        }

        .form-container {
            background: #fff;
            padding: 20px 40px;
            margin: 0 auto 30px auto;
            width: 500px;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }

        .form-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px 20px;
        }

        .form-group {
            display: flex;
            flex-direction: column;
        }

        .form-group label {
            margin-bottom: 5px;
            color: #555;
            font-weight: 600;
        }

        .form-group input[type="text"],
        .form-group input[type="email"] {
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        /* Highlight empty fields */
        .error-field {
            border-color: #e74c3c !important;
            background: #fdecea;
        }

        .form-container input[type="submit"] {
            background-color: #007bff;
            color: white;
            border: none;
            padding: 8px 20px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
            display: block;
            margin: 20px auto 0 auto;
            transition: background-color 0.2s;
        }

        .form-container input[type="submit"]:hover {
            background-color: #0056b3;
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
        table {
            width: 90%;
            margin: 0 auto;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }

        th, td {
            border: 1px solid #ddd;
            padding: 10px 12px;
            text-align: center;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        a {
            text-decoration: none;
            color: #007bff;
            font-weight: 500;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<h2>Supplier Form</h2>

<div class="form-container">
    <form:form id="supplierForm" modelAttribute="supplier" action="suppliers/save" method="post">
        <form:hidden path="supplier_id"/>

        <div class="form-grid">
            <div class="form-group">
                <label>Name:</label>
                <form:input path="name"/>
            </div>

            <div class="form-group">
                <label>Contact Person:</label>
                <form:input path="contact_person"/>
            </div>

            <div class="form-group">
                <label>Phone:</label>
                <form:input path="phone"/>
            </div>

            <div class="form-group">
                <label>Email:</label>
                <form:input path="email"/>
            </div>

            <div class="form-group" style="grid-column: span 2;">
                <label>Address:</label>
                <form:input path="address"/>
            </div>
        </div>

        <input type="submit" value="Save"/>
    </form:form>
	<a href="/pharmacy" class="back-home"> Back to Home</a>
</div>

<h3>Suppliers List</h3>
<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Contact</th>
        <th>Phone</th>
        <th>Email</th>
        <th>Address</th>
        <th>Action</th>
    </tr>
    <c:forEach items="${suppliers}" var="s">
        <tr>
            <td>${s.supplier_id}</td>
            <td>${s.name}</td>
            <td>${s.contact_person}</td>
            <td>${s.phone}</td>
            <td>${s.email}</td>
            <td>${s.address}</td>
            <td>
                <a href="suppliers/edit/${s.supplier_id}">Edit</a> |
                <a href="suppliers/delete/${s.supplier_id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

<!-- ✅ Client-side Validation Script -->
<script>
document.getElementById("supplierForm").addEventListener("submit", function(e) {
    const inputs = document.querySelectorAll("#supplierForm input[type='text'], #supplierForm input[type='email']");
    let emptyFound = false;

    // Reset previous highlights
    inputs.forEach(input => input.classList.remove("error-field"));

    // Check for empty fields
    inputs.forEach(input => {
        if (!input.value.trim()) {
            input.classList.add("error-field");
            emptyFound = true;
        }
    });

    if (emptyFound) {
        alert(" All fields are required!");
        e.preventDefault(); // stop form submission
    }
});
</script>

</body>
</html>
