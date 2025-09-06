<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  <%--   <%@ page import="java.util.*" %>
    <%@ page import="com.*" %> --%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%-- <%

	 /*  List<String> d=(List<String>)request.getAttribute("a");*/
      /* out.print(d);  */
      
       List<Student> res=(List<Student>)request.getAttribute("student");
         for(Student s:res){
             out.print(s.getId()+" "+s.getName()+" "+s.getEmail()); 
         }
%> --%>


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