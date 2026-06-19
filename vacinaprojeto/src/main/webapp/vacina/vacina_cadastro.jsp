<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h1> CADASTRO DE VACINA</h1>
 <form action="<%= request.getContextPath() %>/VacinaAddServlet" method="get">
  Nome: <input id="nome" name="nome" required="required" type="text" placeholder="Pfizer">
  <br> <br> 
  
  Reagente: <input id="reagente" name="reagente" required="required" type="text" placeholder="Generico">
  <br> <br> 
  
  Material: <input id="material" name="material" required="required" type="text" placeholder="Dipirona">
  <br> <br> 
  
  Dose: <input id="dose" name="dose" required="required" type="text" placeholder="140ml"><br>
  <br> <br> 
  
  <br> 
  <input type="submit" value="CADASTRAR">
 </form>
</body>
</html>