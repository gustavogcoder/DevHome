<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%-- 
Este é o menu para cadastro de contratantes.
--%>
<html>
    <head>
        <title>Novo Contratante</title>
        <style>
            body {
                font-family: 'Segoe UI', sans-serif;
                background: #f4f4f9;
                margin: 0;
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
            }header {
                background: #2c3e50;
                color: white;
                padding: 20px;
                text-align: center;
                margin-bottom: 40px;
            }
            .form-container {
                background: white;
                max-width: 500px;
                margin: 0 auto;
                padding: 40px;
                border-radius: 10px;
                box-shadow: 0 4px 15px rgba(0,0,0,0.1);
                border-top: 5px solid #e74c3c; 
            }
            label {
                display: block;
                margin-top: 15px;
                font-weight: bold;
                color: #34495e;
            }
            input {
                width: 100%;
                padding: 12px;
                margin-top: 5px;
                border: 1px solid #bdc3c7;
                border-radius: 5px;
                box-sizing: border-box;
            }
            button {
                width: 100%;
                padding: 15px;
                margin-top: 20px;
                background: #e74c3c;
                color: white;
                border: none;
                border-radius: 5px;
                cursor: pointer;
                font-weight: bold;
            }
            button:hover {
                background: #c0392b;
            }
            .btn-voltar {
                display: block;
                text-align: center;
                margin-top: 15px;
                color: #7f8c8d;
                text-decoration: none;
            }
        </style>
    </head>
    <body>
        <header>
            <img src="img/logo.png" alt="Logo DevHome" class="logo-img">
            <h1>Gestão de Contratantes</h1>
        </header>
        <div class="form-container">
            <h2 style="text-align: center;">Cadastrar Empresa</h2>
            <form action="ContratanteServlet" method="POST">
                <label>Nome da Empresa:</label>
                <input type="text" name="nome" required>

                <label>CNPJ:</label>
                <input type="text" name="cnpj">

                <label>Telefone:</label>
                <input type="text" name="telefone">

                <label>E-mail:</label>
                <input type="email" name="email">

                <button type="submit">Salvar Empresa</button>
            </form>
            <a href="index.jsp" class="btn-voltar">Voltar ao Menu</a>
        </div>
    </body>
</html>
