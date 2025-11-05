<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Medicines</title></head>
<body>
<h2>Medicine Form</h2>

<form:form modelAttribute="medicine" action="medicines/save" method="post">
    <form:hidden path="medicine_id"/>

    Name: <form:input path="name"/><br/>
    Generic Name: <form:input path="generic_name"/><br/>
    Dosage Form: <form:input path="dosage_form"/><br/>
    Strength: <form:input path="strength"/><br/>
    Manufacturer: <form:input path="manufacturer"/><br/>

    <input type="submit" value="Save"/>
</form:form>

<h3>Medicines List</h3>
<table border="1">
    <tr>
        <th>ID</th><th>Name</th><th>Generic Name</th><th>Dosage Form</th>
        <th>Strength</th><th>Manufacturer</th><th>Action</th>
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
                <a href="medicines/delete/${m.medicine_id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
