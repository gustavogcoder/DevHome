<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%-- 
Este é o menu para realizar contratos entre a empresa e o profissional.
--%>
<html>
    <head>
        <title>Novo Contrato</title>
        <style>
            body {
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                background-color: #f4f4f9;
                margin: 0;
                padding: 0;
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
                height: 60px; 
                width: auto;
                border-radius: 50%; 
                background: white; 
                padding: 5px;
            }

            header h1 {
                margin: 0;
                font-size: 24px;
            }

            .form-container {
                background-color: white;
                width: 100%;
                max-width: 500px; 
                margin: 0 auto;   
                padding: 40px;
                border-radius: 10px;
                box-shadow: 0 4px 15px rgba(0,0,0,0.1);
                border-top: 5px solid #2ecc71; 
            }

            h2 {
                text-align: center;
                color: #2c3e50;
                margin-top: 0;
            }

            label {
                display: block;
                margin-top: 15px;
                color: #34495e;
                font-weight: bold;
                font-size: 14px;
            }

            input {
                width: 100%; 
                padding: 12px;
                margin-top: 5px;
                margin-bottom: 10px;
                border: 1px solid #bdc3c7;
                border-radius: 5px;
                box-sizing: border-box; 
                font-size: 16px;
            }

            input:focus {
                border-color: #2ecc71;
                outline: none;
            }

            button {
                width: 100%;
                padding: 15px;
                margin-top: 20px;
                background-color: #2ecc71;
                color: white;
                border: none;
                border-radius: 5px;
                font-size: 16px;
                font-weight: bold;
                cursor: pointer;
                transition: background 0.3s;
            }

            button:hover {
                background-color: #27ae60;
            }

            .btn-voltar {
                display: block;
                text-align: center;
                margin-top: 15px;
                color: #7f8c8d;
                text-decoration: none;
                font-size: 14px;
            }
            
            .btn-voltar:hover {
                color: #2c3e50;
                text-decoration: underline;
            }
        </style>
    </head>
    <body>

        <header>
            <img src="img/logo.png" alt="Logo DevHome" class="logo-img">
            <h1>Sistema de Gestão</h1>
        </header>

        <div class="form-container">
            <h2>Registrar Contrato</h2>
            
            <form action="ContratoServlet" method="POST">
                
                <label>ID do Contratante (Empresa):</label>
                <input type="number" name="idContratante" required placeholder="Ex: 1">
                
                <label>ID do Profissional:</label>
                <input type="number" name="idProfissional" required placeholder="Ex: 1">
                
                <label>ID do Serviço:</label>
                <input type="number" name="idServico" required placeholder="Ex: 1">
                
                <label>Data de Início:</label>
                <input type="date" name="dataInicio">
                
                <label>Data de Término:</label>
                <input type="date" name="dataFim">
                
                <label>Valor Total (R$):</label>
                <input type="number" step="0.01" name="valorTotal" placeholder="0.00">
                
                <button type="submit">Salvar Contrato</button>
                
            </form>

            <a href="index.jsp" class="btn-voltar">Voltar ao Menu</a>
        </div>

    </body>
</html>