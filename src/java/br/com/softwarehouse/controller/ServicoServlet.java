package br.com.softwarehouse.controller;

import br.com.softwarehouse.dao.ServicoDAO;
import br.com.softwarehouse.model.Servico;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ServicoServlet", urlPatterns = {"/ServicoServlet"})
public class ServicoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Servico s = new Servico();
        s.setNomeServico(request.getParameter("nomeServico"));
        s.setDescricao(request.getParameter("descricao"));

        ServicoDAO dao = new ServicoDAO();
        dao.cadastrar(s);

        response.sendRedirect("cadastro_servico.jsp?status=sucesso");
    }
}