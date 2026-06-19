<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1> CADASTRO DE APLICANTE</h1>
 <form action="<%= request.getContextPath() %>/AplicanteAddServlet" method="get">
  Nome: <input id="nome" name="nome" required="required" type="text" placeholder="Enfermeiro  Paulo" />
  <br> <br> 
  
  Sexo: <select   name="sexo" required>
  <option value="Masculino">MASCULINO</option>
  <option value="Feminino">FEMININO</option>
  <option value="Indefinido">INDEFINIDO</option>
  </select>
  <br> <br>  
  
  Idade: <input id="idade" name="idade" required="required" type="text" placeholder="45" />
  <br> <br> 
  
  CPF: <input id="cpf" name="cpf" required="required" type="text" placeholder="1231290481-24" />
  <br> <br> 
  
  CRM: <input id="crm" name="crm" required="required" type="text" placeholder="123124215" /><br>
  <br> <br> 
  
  <br> 
  <input type="submit" value="CADASTRAR">
  </form>
  <body>
</html>