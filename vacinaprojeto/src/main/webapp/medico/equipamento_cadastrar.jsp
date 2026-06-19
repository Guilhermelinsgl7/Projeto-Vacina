<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h1> CADASTRO DE EQUIPAMENTO PERTENCENTE AO MEDICO</h1>
 <form action="<%= request.getContextPath() %>/EquipamentoSalvarServlet" method="get">
  CPF MEDICO: <input type="text" name="cpf">
  <br> <br> 
  NOME DO EQUIPAMENTO: <input id="nomeEquip" name="nomeEquip" required="required" type="text" placeholder="Esteroscopio" />
  <br> <br> 
  <input type='hidden' name='id' value='0'/>
   Codigo do Equipamento: <input id="codEquip" name="codEquip" required="required" type="text" placeholder="18274" />
  <br> <br> 
  
  Tipo do Equipamento: <input id="tipoEquip" name="tipoEquip" required="required" type="text" placeholder="Eletronico" />
  <br> <br> 
 
  <input type="submit" value="SALVAR NOVO EQUIPAMENTO">
 </form>
</body>
</html>