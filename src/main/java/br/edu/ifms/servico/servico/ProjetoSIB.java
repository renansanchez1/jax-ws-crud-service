package br.edu.ifms.servico.servico;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.modelo.Projeto;
import br.edu.ifms.servico.dao.ProjetoDao;
import br.edu.ifms.servico.dao.ProjetoImpl;
import br.edu.ifms.servico.util.Conexao;
import jakarta.jws.WebService;

@WebService(endpointInterface = "br.edu.ifms.servico.servico.ProjetoSEI")
public class ProjetoSIB implements ProjetoSEI {

    @Override
    public long adicionar(Projeto projeto) {
        try (Connection con = Conexao.getConnection()) {
            ProjetoDao dao = new ProjetoImpl(con);
            return dao.adicionar(projeto);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public Projeto alterar(Projeto projeto) {
        try (Connection con = Conexao.getConnection()) {
            ProjetoDao dao = new ProjetoImpl(con);
            return dao.alterar(projeto);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean apagar(long id) {
        try (Connection con = Conexao.getConnection()) {
            ProjetoDao dao = new ProjetoImpl(con);
            return dao.apagar(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Projeto> listar() {
        try (Connection con = Conexao.getConnection()) {
            ProjetoDao dao = new ProjetoImpl(con);
            return dao.listar();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Projeto ler(long id) {
        try (Connection con = Conexao.getConnection()) {
            ProjetoDao dao = new ProjetoImpl(con);
            return dao.ler(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
