package br.com.softwarehouse.controller;

import br.com.softwarehouse.dao.ContratoDAO;
import br.com.softwarehouse.model.Contrato;
import java.io.IOException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ContratoServlet", urlPatterns = {"/ContratoServlet"})
public class ContratoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1- Pegar os dados do formulário HTML
        int idContratante = Integer.parseInt(request.getParameter("idContratante"));
        int idProfissional = Integer.parseInt(request.getParameter("idProfissional"));
        int idServico = Integer.parseInt(request.getParameter("idServico"));
        
        String dtInicioStr = request.getParameter("dataInicio");
        String dtFimStr = request.getParameter("dataFim");
        Date dataInicio = dtInicioStr.isEmpty() ? null : Date.valueOf(dtInicioStr);
        Date dataFim = dtFimStr.isEmpty() ? null : Date.valueOf(dtFimStr);
        
        double valorTotal = Double.parseDouble(request.getParameter("valorTotal"));

        // 2- Preencher o Objeto Modelo
        Contrato contrato = new Contrato();
        contrato.setIdContratante(idContratante);
        contrato.setIdProfissional(idProfissional);
        contrato.setIdServico(idServico);
        contrato.setDataInicio(dataInicio);
        contrato.setDataFim(dataFim);
        contrato.setValorTotal(valorTotal);

        // 3- Chamar o DAO para salvar no banco
        ContratoDAO dao = new ContratoDAO();
        dao.cadastrar(contrato);

        // 4- Responder ao usuário ("<a href='index.jsp'>Voltar</a>");
        response.getWriter().println("<h1>Contrato salvo com sucesso!</h1>");
        response.getWriter().println("<a href='index.jsp'>Voltar ao Menu</a>");
    }
}