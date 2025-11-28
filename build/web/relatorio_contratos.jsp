<%@page import="java.util.List"%>
<%@page import="br.com.softwarehouse.dao.ConsultaDAO"%>
<%@page import="br.com.softwarehouse.model.ContratoDetalhado"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%-- 
Este é o menu lista de todos os contratos que estão cadastrados no banco de dados.
--%>
<html>
    <head>
        <title>Relatório de Contratos</title>
        <style>
            body {
                font-family: 'Segoe UI', sans-serif;
                background: #f4f4f9;
                padding: 20px;
            }
            header {
                background-color: #2c3e50;
                color: white;
                padding: 10px 20px; 
                margin-bottom: 40px;
                
                display: flex;
                align-items: center;
                justify-content: flex-start;
                gap: 20px; 
            }
            
            .logo-img {
                height: 130px; 
                border-radius: 50%; 
                background: white; 
                padding: 0px;
            }

            header h1 {
                margin: 0;
                font-size: 24px;
            }
            .tabela-container {
                background: white;
                padding: 20px;
                border-radius: 10px;
                box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            }
            table {
                width: 100%;
                border-collapse: collapse;
            }
            th, td {
                padding: 12px;
                border-bottom: 1px solid #ddd;
                text-align: left;
            }
            th {
                background-color: #2ecc71;
                color: white;
            } 
            h1 {
                color: #2c3e50;
            }
            .btn-voltar {
                display: inline-block;
                margin-bottom: 20px;
                text-decoration: none;
                color: #34495e;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <a href="index.jsp" class="btn-voltar">← Voltar ao Menu</a>

        <div class="tabela-container">
            <img src="img/logo.png" alt="Logo DevHome" class="logo-img">
            <h1>Contratos Ativos (Detalhado)</h1>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Empresa (Cliente)</th>
                        <th>Profissional</th>
                        <th>Serviço</th>
                        <th>Início</th>
                        <th>Fim</th>
                        <th>Valor</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        ConsultaDAO dao = new ConsultaDAO();
                        List<ContratoDetalhado> lista = dao.listarContratosComNomes();

                        for (ContratoDetalhado c : lista) {
                    %>
                    <tr>
                        <td>#<%= c.getIdContrato()%></td>
                        <td style="font-weight:bold;"><%= c.getNomeContratante()%></td>
                        <td><%= c.getNomeProfissional()%></td>
                        <td><%= c.getNomeServico()%></td>
                        <td><%= c.getDataInicio()%></td>
                        <td><%= c.getDataFim()%></td>

                        <td style="color: green;">R$ <%= c.getValorTotal()%></td>
                    </tr>
                    <% } %>
                </tbody>
            </table>

            <% if (lista.isEmpty()) { %>
            <p>Nenhum contrato encontrado.</p>
            <% }%>
        </div>
    </body>
</html>