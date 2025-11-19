package br.edu.ifms.servico.dao;

import java.util.List;
import br.edu.ifms.modelo.Projeto;



public interface ProjetoDao {

    public long adicionar(Projeto projeto);

    public Projeto alterar(Projeto projeto);

    public boolean apagar(long id);

    public List<Projeto> listar();

    public Projeto ler(long id);
}
