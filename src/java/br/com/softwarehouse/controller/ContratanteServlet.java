package br.com.softwarehouse.controller;

import br.com.softwarehouse.dao.ContratanteDAO;
import br.com.softwarehouse.model.Contratante;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "ContratanteServlet", urlPatterns = {"/ContratanteServlet"})
public class ContratanteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Contratante c = new Contratante();
        c.setNome(request.getParameter("nome"));
        c.setCnpj(request.getParameter("cnpj"));
        c.setTelefone(request.getParameter("telefone"));
        c.setEmail(request.getParameter("email"));

        ContratanteDAO dao = new ContratanteDAO();
        dao.cadastrar(c);

        response.sendRedirect("cadastro_contratante.jsp?status=sucesso");
    }
}
