<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Medicines</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f7fa;
            margin: 0;
            padding: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            padding-top: 40px;
            color: #333;
        }

        .form-container {
            background: #fff;
            padding: 60px 80px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.25);
            width: 1200px;
        }

        h2, h3 {
            color: #2c3e50;
            text-align: center;
        }

        .form-row {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
        }

        .form-group {
            flex: 0 0 48%;
            display: flex;
            flex-direction: column;
        }

        form label {
            font-weight: bold;
            margin-bottom: 6px;
            font-size: 16px;
        }

        form input[type="text"] {
            padding: 12px;
            font-size: 16px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        .submit-btn {
            margin: 25px auto 0 auto;
            display: block;
            padding: 10px 20px;
            font-size: 14px;
            background: #3498db;
            color: #fff;
            font-weight: bold;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        .submit-btn:hover {
            background: #1d6fa5;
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
            width: 100%;
            margin-top: 50px;
            border-collapse: collapse;
            background: #fff;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
        }

        th, td {
            padding: 16px 20px;
            border-bottom: 1px solid #ddd;
            text-align: center;
            font-size: 16px;
        }

        th {
            background: #2c3e50;
            color: white;
            text-transform: uppercase;
            letter-spacing: 0.05em;
        }

        tr:hover {
            background: #f1f1f1;
        }

        a {
            text-decoration: none;
            color: #3498db;
            font-weight: bold;
        }

        a:hover {
            color: #1d6fa5;
        }

        a.delete {
            color: #e74c3c;
        }

        a.delete:hover {
            color: #c0392b;
        }

        /* Highlight empty fields */
        .error-field {
            border-color: #e74c3c !important;
            background: #fdecea;
        }
    </style>
</head>
<body>
<div class="form-container">
    <h2>Medicine Form</h2>

    <form:form id="medicineForm" modelAttribute="medicine" action="medicines/save" method="post">
        <form:hidden path="medicine_id"/>

        <div class="form-row">
            <div class="form-group">
                <label>Name:</label>
                <form:input path="name"/>
            </div>
            <div class="form-group">
                <label>Generic Name:</label>
                <form:input path="generic_name"/>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Dosage Form:</label>
                <form:input path="dosage_form"/>
            </div>
            <div class="form-group">
                <label>Strength:</label>
                <form:input path="strength"/>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group" style="flex: 100%;">
                <label>Manufacturer:</label>
                <form:input path="manufacturer"/>
            </div>
        </div>

        <input type="submit" value="Save" class="submit-btn"/>
    </form:form>
	<a href="/pharmacy" class="back-home"> Back to Home</a>

    <h3>Medicines List</h3>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Generic Name</th>
            <th>Dosage Form</th>
            <th>Strength</th>
            <th>Manufacturer</th>
            <th>Action</th>
        </tr>
        <c:forEach items="${medicines}" var="m">
            <tr>
                <td>${m.medicine_id}</td>
                <td>${m.name}</td>
                <td>${m.generic_name}</td>
                <td>${m.dosage_form}</td>
                <td>${m.strength}</td>
                <td>${m.manufacturer}</td>
                <td>
                    <a href="medicines/edit/${m.medicine_id}">Edit</a> |
                    <a href="medicines/delete/${m.medicine_id}" class="delete">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>

<!-- ✅ Client-side Validation Script -->
<script>
document.getElementById("medicineForm").addEventListener("submit", function(e) {
    // Get all text inputs
    const inputs = document.querySelectorAll("#medicineForm input[type='text']");
    let emptyFound = false;

    // Reset previous error styles
    inputs.forEach(input => input.classList.remove("error-field"));

    // Check for empty fields
    inputs.forEach(input => {
        if (!input.value.trim()) {
            emptyFound = true;
            input.classList.add("error-field");
        }
    });

    if (emptyFound) {
        alert(" All fields are required!");
        e.preventDefault(); // Stop form from submitting
    }
});
</script>
</body>
</html>
