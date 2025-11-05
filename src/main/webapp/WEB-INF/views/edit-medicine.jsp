<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Edit Medicine</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f7fa;
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .form-container {
            background: #fff;
            padding: 30px 40px;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            width: 400px;
        }

        h2 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 20px;
        }

        form label {
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }

        form input[type="text"] {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        form input[type="submit"] {
            margin-top: 20px;
            padding: 12px;
            width: 100%;
            background: #27ae60;
            color: #fff;
            font-weight: bold;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        form input[type="submit"]:hover {
            background: #1e8449;
        }

        .back-link {
            display: block;
            margin-top: 15px;
            text-align: center;
            text-decoration: none;
            color: #3498db;
            font-weight: bold;
        }

        .back-link:hover {
            color: #1d6fa5;
        }
    </style>
</head>
<body>

<div class="form-container">
    <h2>Edit Medicine</h2>

	<form:form modelAttribute="medicine"
	           action="${pageContext.request.contextPath}/medicines/update/${medicine.medicine_id}"
	           method="post">
	    <form:hidden path="medicine_id"/>
        <label>Name:</label>
        <form:input path="name"/>

        <label>Generic Name:</label>
        <form:input path="generic_name"/>

        <label>Dosage Form:</label>
        <form:input path="dosage_form"/>

        <label>Strength:</label>
        <form:input path="strength"/>

        <label>Manufacturer:</label>
        <form:input path="manufacturer"/>

        <input type="submit" value="Update"/>
    </form:form>

    <a href="${pageContext.request.contextPath}/medicines" class="back-link">← Back to Medicines List</a>
</div>

</body>
</html>
