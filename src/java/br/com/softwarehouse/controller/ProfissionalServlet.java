package br.com.softwarehouse.controller;

import br.com.softwarehouse.dao.ProfissionalDAO;
import br.com.softwarehouse.model.Profissional;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfissionalServlet", urlPatterns = {"/ProfissionalServlet"})
public class ProfissionalServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Profissional p = new Profissional();
        p.setNome(request.getParameter("nome"));
        p.setEspecialidade(request.getParameter("especialidade"));
        p.setSenioridade(request.getParameter("senioridade"));
        p.setValorHora(Double.parseDouble(request.getParameter("valorHora")));

        ProfissionalDAO dao = new ProfissionalDAO();
        dao.cadastrar(p);

        response.sendRedirect("cadastro_profissional.jsp?status=sucesso");
    }
}
