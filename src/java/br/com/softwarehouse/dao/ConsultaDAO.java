package br.com.softwarehouse.dao;

import br.com.softwarehouse.model.ContratoDetalhado;
import br.com.softwarehouse.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public List<ContratoDetalhado> listarContratosComNomes() {
        List<ContratoDetalhado> lista = new ArrayList<>();
        
        String sql = "SELECT c.id_contrato, c.data_inicio, c.data_fim, c.valor_total, " +
                     "emp.nome AS nome_empresa, " +
                     "prof.nome AS nome_profissional, " +
                     "serv.nome_servico " +
                     "FROM contrato c " +
                     "INNER JOIN contratante emp ON c.id_contratante = emp.id_contratante " +
                     "INNER JOIN profissional prof ON c.id_profissional = prof.id_profissional " +
                     "INNER JOIN servico serv ON c.id_servico = serv.id_servico";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ContratoDetalhado cd = new ContratoDetalhado();
                cd.setIdContrato(rs.getInt("id_contrato"));
                cd.setDataInicio(rs.getDate("data_inicio"));
                cd.setDataFim(rs.getDate("data_fim"));
                cd.setValorTotal(rs.getDouble("valor_total"));
                
                cd.setNomeContratante(rs.getString("nome_empresa"));
                cd.setNomeProfissional(rs.getString("nome_profissional"));
                cd.setNomeServico(rs.getString("nome_servico"));

                lista.add(cd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}