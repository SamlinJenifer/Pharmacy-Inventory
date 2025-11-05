<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Branches</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f7fa;
            margin: 20px;
            color: #333;
        }

        h2 {
            text-align: center;
            color: #2c3e50;
        }

        h3 {
            color: #2c3e50;
        }

        form {
            background: #fff;
            padding: 20px;
            margin: 0 auto 20px auto;
            border-radius: 6px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
            width: 400px;
        }

        form label {
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }

        form input[type="text"],
        form input[type="number"] {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        form input[type="submit"] {
            margin-top: 15px;
            padding: 10px;
            width: 100%;
            background: #3498db;
            color: #fff;
            font-weight: bold;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        form input[type="submit"]:hover {
            background: #1d6fa5;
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

        table {
            width: 100%;
            border-collapse: collapse;
            background: #fff;
            border-radius: 6px;
            overflow: hidden;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }

        th, td {
            padding: 12px 15px;
            border-bottom: 1px solid #ddd;
            text-align: center;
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
    </style>
</head>
<body>

    <h2>Branch Form</h2>

    <form:form modelAttribute="branch" action="branches/save" method="post">
        <form:hidden path="branchId"/>
        <label>Name:</label>
        <form:input path="name"/><br/>

        <label>Address:</label>
        <form:input path="address"/><br/>

        <label>Phone:</label>
        <form:input path="phone"/><br/>

        <input type="submit" value="Save"/>
    </form:form>

    <!-- Centered Back to Home link below the form -->
    <a href="/pharmacy" class="back-home"> Back to Home</a>

    <h3>Branches List</h3>
    <table>
        <tr>
            <th>ID</th><th>Name</th><th>Address</th><th>Phone</th><th>Action</th>
        </tr>
        <c:forEach items="${branches}" var="b">
            <tr>
                <td>${b.branchId}</td>
                <td>${b.name}</td>
                <td>${b.address}</td>
                <td>${b.phone}</td>
                <td>
                    <a href="branches/edit/${b.branchId}">Edit</a> |
                    <a href="branches/delete/${b.branchId}" class="delete">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <script>
        document.querySelector("form").addEventListener("submit", function(e) {
            const name = document.querySelector("[name='name']").value.trim();
            const address = document.querySelector("[name='address']").value.trim();
            const phone = document.querySelector("[name='phone']").value.trim();

            if (!name || !address || !phone) {
                alert("All fields are required!");
                e.preventDefault();
            }
        });
    </script>

</body>
</html>
