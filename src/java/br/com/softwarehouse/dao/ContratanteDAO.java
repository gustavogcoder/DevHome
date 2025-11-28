package br.com.softwarehouse.dao;

import br.com.softwarehouse.model.Contratante;
import br.com.softwarehouse.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ContratanteDAO {
    public void cadastrar(Contratante c) {
        String sql = "INSERT INTO contratante (nome, cnpj, telefone, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCnpj());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getEmail());
            stmt.execute();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



