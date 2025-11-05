<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Suppliers</title></head>
<body>
<h2>Supplier Form</h2>

<form:form modelAttribute="supplier" action="suppliers/save" method="post">
    <form:hidden path="supplier_id"/>

    Name: <form:input path="name"/><br/>
    Contact Person: <form:input path="contact_person"/><br/>
    Phone: <form:input path="phone"/><br/>
    Email: <form:input path="email"/><br/>
    Address: <form:input path="address"/><br/>

    <input type="submit" value="Save"/>
</form:form>

<h3>Suppliers List</h3>
<table border="1">
    <tr>
        <th>ID</th><th>Name</th><th>Contact</th><th>Phone</th>
        <th>Email</th><th>Address</th><th>Action</th>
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
</body>
</html>
