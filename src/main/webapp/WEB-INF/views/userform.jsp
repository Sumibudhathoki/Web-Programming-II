<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>User Registration</title>
</head>
<body>
<h2>User Registration Form</h2>

<form:form action="processForm" method="post" modelAttribute="user">
    Name: <br>
    <form:input path="name"/> <br><br>

    Email: <br>
    <form:input path="email"/> <br><br>

    Password: <br>
    <form:password path="password"/> <br><br>

    <input type="submit" value="Register">
</form:form>

</body>
</html>