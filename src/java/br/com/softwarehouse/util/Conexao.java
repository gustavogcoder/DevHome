package br.com.softwarehouse.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/software_house_db";
    private static final String USER = "root"; // Seu usuário
    private static final String PASS = "";     // Sua senha

    public static Connection getConexao() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

// Esta é a classe que faz a conexão com o banco de dados. 