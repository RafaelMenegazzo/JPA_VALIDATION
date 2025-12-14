<%-- 
    Document   : ListaPessoas
    Created on : 10 de dez. de 2025, 08:49:05
    Author     : rafael
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.rafa.teste.model.Pessoa"%>
<%@page import="com.rafa.teste.dao.PessoaDao" %>
<%@page import="java.util.List" %>

<%

Integer id = (Integer) session.getAttribute("empresaId");
PessoaDao pd = PessoaDao.getInstance();
List<Pessoa> lp = pd.listarTodos(id);


%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de pessoas</title>
    </head>
    <body>
        <table border="1">
    <tr>
        <th>Nome</th>
    </tr>
    <% for (Pessoa p : lp) { %>
    <tr>
        <td><%= p.getNome()%></td>
    </tr>
    <% } %>
</table>

<a href="Cadastro.jsp">Cadastro</a>
    </body>
</html>
