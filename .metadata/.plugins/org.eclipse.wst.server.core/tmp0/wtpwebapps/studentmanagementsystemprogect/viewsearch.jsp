<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
      <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<table border=2px>
<tr>
<th>Id</th>
<th>Name</th>
<th>Email</th>
<th>Delete</th>
</tr>
<c:forEach var="stu" items="${student}">
<tr>
<td>${stu.id}</td>
<td>${stu.name}</td>
<td>${stu.email}</td>
<td><a href="delete?id=${stu.id}">delete</a></td>
</tr>
</c:forEach>
</table>
</body>
</html>