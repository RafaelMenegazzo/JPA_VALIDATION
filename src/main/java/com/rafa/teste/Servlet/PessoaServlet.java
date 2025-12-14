/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.rafa.teste.Servlet;


import com.rafa.teste.dao.EmpresaDAO;

import com.rafa.teste.dao.PessoaDao;
import com.rafa.teste.model.Empresa;
import com.rafa.teste.model.Pessoa;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author rafael
 */
@WebServlet("/pessoa")
public class PessoaServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
          try {
            String nome = request.getParameter("nome");

           
            Integer empId = (Integer) request.getSession().getAttribute("empresaId");

            if (empId == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            
            EmpresaDAO empresaDao = EmpresaDAO.getInstance();
            Empresa empresa = empresaDao.retEmpresa(empId);

            Pessoa p = new Pessoa();
            p.setNome(nome);
            p.setEmpresa(empresa); 

            PessoaDao pd = PessoaDao.getInstance();
            pd.inserir(p);

            response.sendRedirect("ListaPessoas.jsp");

        } catch (Exception e) {
            e.printStackTrace(); 
            response.sendRedirect("Cadastro.jsp?erro=1");
        }
   }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
