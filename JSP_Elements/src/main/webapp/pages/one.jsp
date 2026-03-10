<%@ page language="java"   isElIgnored="false" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%



String name="Mega";


     session.setAttribute("name",name);
     String myname = (String) session.getAttribute("name");
     
     application.setAttribute("city","Hyderabad");
     
     out.print(myname);

%>
<br>

Name using JSP Expression<%=session.getAttribute("name") %>
<br>

Name using EL Expression : ${name}

</body>
</html>