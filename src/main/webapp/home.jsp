<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.rafa.teste.dao.EmpresaDAO" %>
<%@ page import="com.rafa.teste.model.Empresa" %>
<%@page import="com.rafa.teste.model.Usuario"%>
<%@page import="com.rafa.teste.model.UserEmpresa"%>
<%@page import="com.rafa.teste.dao.UserEmpresaDao"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Autenticação</title>
</head>
<body>

<fieldset autofocus="autofocus" 
style="align-content: center; width: 100%; margin:auto; text-align: center;
 max-width: 600px; justify-content: center; min-height: 60vh; border-radius: 30px;
 background-color: silver">


	<div style="
	 justify-content: center; align-content: center ">
		<form action="${pageContext.request.contextPath}/userEmpresa" method="post">
		<input type="text" name="login" placeholder="login">
		<br>	
		<input type="password" name="password" placeholder="Senha"> 
		<br>
		<select name="empresaSelect">
		<option>Teste</option>
                <%
              
                EmpresaDAO e = EmpresaDAO.getInstance();
                List<Empresa> empresas = e.listarTodos();
                
                for(Empresa em : empresas){
                    %>
                    <option value="<%= em.getIdEmpresa() %>">
                        <%= em.getNomeEmpresa() %>
                    </option>
                <%    
                }
                
                %>
		</select>	

                <br>
		<input type="submit" value="Acessar">
		</form>
	</div>

</fieldset>

</body>
</html>