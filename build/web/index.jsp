<%-- 
    Document   : index
    Created on : 18 de set. de 2025, 19:12:40
    Author     : Gustavo, Marcel e Matheus.
--%>
<%-- 
Este é o menu principal.
--%>
<!DOCTYPE html>
<html>
    <head>
        <title>Software House - Início</title>
        <style>
            body {
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                background-color: #f4f4f9;
                margin: 0;
                padding: 0;
                text-align: center;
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
            
            .menu-container {
                display: flex;
                justify-content: center;
                flex-wrap: wrap;
                gap: 20px;
                max-width: 1000px;
                margin: 0 auto;
            }
            
            .card {
                background: white;
                width: 200px;
                padding: 30px;
                border-radius: 10px;
                box-shadow: 0 4px 8px rgba(0,0,0,0.1);
                text-decoration: none;
                color: #333;
                transition: transform 0.2s, box-shadow 0.2s;
                border-top: 5px solid #3498db;
            }
            
            .card:hover {
                transform: translateY(-5px);
                box-shadow: 0 8px 16px rgba(0,0,0,0.2);
                cursor: pointer;
            }
            
            .card h3 { margin-top: 10px; margin-bottom: 5px; color: #2c3e50; }
            .card p { font-size: 14px; color: #7f8c8d; }
            .icon { font-size: 40px; display: block; margin-bottom: 10px; }
            
            .border-contratante { border-color: #e74c3c; }
            .border-profissional { border-color: #f1c40f; }
            .border-servico { border-color: #9b59b6; }
            .border-contrato { border-color: #2ecc71; }

        </style>
    </head>
    <body>
    <header>
        <img src="img/logo.png" alt="Logo DevHome" class="logo-img">
        
        <h1>Sistema de Gestão - Software House</h1>
    </header>

        <div class="menu-container">
            
            <a href="cadastro_contratante.jsp" class="card border-contratante">
                <h3>Contratantes</h3>
                <p>Gerenciar Empresas</p>
            <%--
            Ao clicar aqui, o usuário seria levado para uma tela onde pode cadastrar,
            editar ou excluir as empresas clientes.
            --%>
            </a>

            <a href="cadastro_profissional.jsp" class="card border-profissional">
                <h3>Profissionais</h3>
                <p>Devs e Designers</p>
            <%--
            Ao clicar aqui, leva para a tela de gestão da equipe técnica.
            É onde você cadastra os programadores (Java, Python) 
            e define o valor da hora e senioridade (JR, PL, SR).
            --%>
            </a>

            <a href="cadastro_servico.jsp" class="card border-servico">
                <h3>Serviços</h3>
                <p>Tipos de Projetos</p>
            <%--
            Ao clicar aqui, leva para a tela de catálogo.
            É onde a empresa define o que ela vende (ex: "Desenvolvimento Mobile",
            "Consultoria de Banco de Dados").
            --%>
            </a>

            <a href="form_contrato.jsp" class="card border-contrato">
                <h3>Novo Contrato</h3>
                <p>Criar Vínculos</p>
            <%--
            Essa tela puxaria os dados das três telas anteriores para fechar um negócio.
            --%>
            </a>
            
            <a href="relatorio_contratos.jsp" class="card border-contrato">
            <h3>Consultar Contratos</h3>
            <p>Verificar Disponibilidades</p>
            <%--
            Ao clicar aqui, leva para tela dos contratos já feitos.
            Para que o cliente tenha ciência de todas as disponibilidades.
            --%>
            </a>

        </div>

    </body>
</html>