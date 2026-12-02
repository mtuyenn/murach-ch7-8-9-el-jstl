<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>

<h1>List of albums</h1>

<c:if test="${cookie.firstNameCookie.value != null}">
    <p>Welcome back, <c:out value="${cookie.firstNameCookie.value}"/></p>
</c:if>

<p>User Email: <c:out value="${cookie.userEmail.value}"/></p>

<p>
<a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=8601">
    86 (the band) - True Life Songs and Pictures
</a><br>

<a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=pf01">
    Paddlefoot - The First CD
</a><br>

<a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=pf02">
    Paddlefoot - The Second CD
</a><br>

<a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=jr01">
    Joe Rut - Genuine Wood Grained Finish
</a>
</p>

<p><a href="${pageContext.request.contextPath}/">&larr; Back to Home</a></p>

</body>
</html>
