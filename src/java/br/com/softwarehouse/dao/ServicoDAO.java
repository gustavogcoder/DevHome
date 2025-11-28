package br.com.softwarehouse.dao;

import br.com.softwarehouse.model.Servico;
import br.com.softwarehouse.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ServicoDAO {
    public void cadastrar(Servico s) {
        String sql = "INSERT INTO servico (nome_servico, descricao) VALUES (?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, s.getNomeServico());
            stmt.setString(2, s.getDescricao());
            stmt.execute();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}