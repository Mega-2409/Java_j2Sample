<%@ page language="java" import="com.wipro.bean.Product" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
       <h1> SUCCESS PAGE</h1>
       
       Session using Scriplet <br>
       
       <%
       Product p1 = (Product) session.getAttribute("p1");
       out.print(p1);
       
       %>
</body>
</html>