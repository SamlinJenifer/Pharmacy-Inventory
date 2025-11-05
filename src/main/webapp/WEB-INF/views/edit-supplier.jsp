<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Edit Supplier</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        /* Centered form container */
        .form-container {
            background: #fff;
            padding: 20px 40px;
            margin: 30px auto;
            width: 500px;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }

        /* Two-column grid layout */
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

        /* Address spans both columns */
        .form-group.full-width {
            grid-column: span 2;
        }

        /* Submit button */
        input[type="submit"] {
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

        input[type="submit"]:hover {
            background-color: #0056b3;
        }

        /* Back link styling */
        .back-link {
            text-align: center;
            margin-top: 20px;
        }

        .back-link a {
            text-decoration: none;
            color: #007bff;
            font-weight: 500;
        }

        .back-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<h2>Edit Supplier</h2>

<div class="form-container">
    <form:form modelAttribute="supplier" action="${pageContext.request.contextPath}/suppliers/update" method="post">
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

            <div class="form-group full-width">
                <label>Address:</label>
                <form:input path="address"/>
            </div>
        </div>

        <input type="submit" value="Save Changes"/>
    </form:form>
</div>

<div class="back-link">
    <a href="${pageContext.request.contextPath}/suppliers">Back to Suppliers List</a>
</div>

</body>
</html>
