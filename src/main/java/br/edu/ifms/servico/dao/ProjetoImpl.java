package br.edu.ifms.servico.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.modelo.Projeto;

public class ProjetoImpl implements ProjetoDao {

    private Connection connection;

    public ProjetoImpl(Connection connection) {
        this.connection = connection;
    }

    // -------------------------------------------------------
    // ADICIONAR
    // -------------------------------------------------------
    @Override
    public long adicionar(Projeto projeto) {
        long id = 0;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            if (projeto.getDataInicio() == null) {
                projeto.setDataInicio(new java.util.Date());
            }

            String sql = "INSERT INTO projeto (nome, descricao, data_inicio) "
                       + "VALUES (?, ?, ?) RETURNING id";

            stmt = this.connection.prepareStatement(sql);
            stmt.setString(1, projeto.getNome());
            stmt.setString(2, projeto.getDescricao());
            stmt.setTimestamp(3, new java.sql.Timestamp(projeto.getDataInicio().getTime()));

            rs = stmt.executeQuery();
            if (rs.next()) {
                id = rs.getLong(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
        }

        return id;
    }

    // -------------------------------------------------------
    // ALTERAR
    // -------------------------------------------------------
    @Override
    public Projeto alterar(Projeto projeto) {
        PreparedStatement stmt = null;

        try {
            if (projeto.getDataInicio() == null) {
                projeto.setDataInicio(new java.util.Date());
            }

            String sql = "UPDATE projeto SET nome = ?, descricao = ?, data_inicio = ? WHERE id = ?";

            stmt = this.connection.prepareStatement(sql);
            stmt.setString(1, projeto.getNome());
            stmt.setString(2, projeto.getDescricao());
            stmt.setTimestamp(3, new java.sql.Timestamp(projeto.getDataInicio().getTime()));
            stmt.setLong(4, projeto.getId());
            stmt.executeUpdate();

            return ler(projeto.getId());

        } catch (SQLException e) {
            e.printStackTrace();
            return null;

        } finally {
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
        }
    }

    // -------------------------------------------------------
    // APAGAR
    // -------------------------------------------------------
    @Override
    public boolean apagar(long id) {
        PreparedStatement stmt = null;

        try {
            String sql = "DELETE FROM projeto WHERE id = ?";
            stmt = this.connection.prepareStatement(sql);
            stmt.setLong(1, id);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
        }
    }

    // -------------------------------------------------------
    // LISTAR
    // -------------------------------------------------------
    @Override
    public List<Projeto> listar() {
        List<Projeto> projetos = new ArrayList<>();
        Statement stmt = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT * FROM projeto ORDER BY id";
            stmt = this.connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Projeto pr = new Projeto();
                pr.setId(rs.getLong("id"));
                pr.setNome(rs.getString("nome"));
                pr.setDescricao(rs.getString("descricao"));

                java.sql.Timestamp ts = rs.getTimestamp("data_inicio");
                pr.setDataInicio(ts != null ? new java.util.Date(ts.getTime()) : new java.util.Date());

                projetos.add(pr);
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
        }

        return projetos;
    }

    // -------------------------------------------------------
    // LER
    // -------------------------------------------------------
    @Override
    public Projeto ler(long id) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Projeto projeto = null;

        try {
            String sql = "SELECT * FROM projeto WHERE id = ?";
            stmt = this.connection.prepareStatement(sql);
            stmt.setLong(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                projeto = new Projeto();
                projeto.setId(rs.getLong("id"));
                projeto.setNome(rs.getString("nome"));
                projeto.setDescricao(rs.getString("descricao"));

                java.sql.Timestamp ts = rs.getTimestamp("data_inicio");
                projeto.setDataInicio(ts != null ? new java.util.Date(ts.getTime()) : new java.util.Date());
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
        }

        return projeto;
    }
}
