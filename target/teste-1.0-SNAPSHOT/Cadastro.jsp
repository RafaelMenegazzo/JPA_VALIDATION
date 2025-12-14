<%-- 
    Document   : Cadastro
    Created on : 10 de dez. de 2025, 08:49:24
    Author     : rafael
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Integer id =  (Integer )session.getAttribute("empresaId");
    
if (id == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastramento de Pessoas</title>
    </head>
    <body>
        <fieldset>
            
            <form action="${pageContext.request.contextPath}/pessoa" method="post">
                <input type="text" name="nome" placeholder="Digite o nome da pessoa">
                <input type="hidden" name="id" value="<%= id %>"> 
                <input type="submit" name="Cadastro"> 
            
            </form>
            
        </fieldset>
    </body>
</html>
