package br.com.softwarehouse.dao;

import br.com.softwarehouse.model.Profissional;
import br.com.softwarehouse.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProfissionalDAO {
    public void cadastrar(Profissional p) {
        String sql = "INSERT INTO profissional (nome, especialidade, senioridade, valor_hora) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEspecialidade());
            stmt.setString(3, p.getSenioridade());
            stmt.setDouble(4, p.getValorHora());
            stmt.execute();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}