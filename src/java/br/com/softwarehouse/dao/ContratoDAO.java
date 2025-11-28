package br.com.softwarehouse.dao;

import br.com.softwarehouse.model.Contrato;
import br.com.softwarehouse.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ContratoDAO {
    
    public void cadastrar(Contrato c) {
        String sql = "INSERT INTO contrato (id_contratante, id_profissional, id_servico, data_inicio, data_fim, valor_total) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, c.getIdContratante());
            stmt.setInt(2, c.getIdProfissional());
            stmt.setInt(3, c.getIdServico());
            stmt.setDate(4, c.getDataInicio());
            stmt.setDate(5, c.getDataFim());
            stmt.setDouble(6, c.getValorTotal());
            
            stmt.execute();
            System.out.println("Contrato cadastrado com sucesso!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}