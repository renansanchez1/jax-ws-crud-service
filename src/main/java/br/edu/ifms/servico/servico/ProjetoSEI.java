package br.edu.ifms.servico.servico;

import java.util.List;

import br.edu.ifms.modelo.Projeto;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.Style;

@WebService
@SOAPBinding(style = Style.DOCUMENT)
public interface ProjetoSEI {
    
    @WebMethod
    public long adicionar(Projeto projeto);
    
    @WebMethod
    public Projeto alterar(Projeto projeto);
    
    @WebMethod
    public boolean apagar(long id);
    
    @WebMethod
    public List<Projeto> listar();
    
    @WebMethod
    public Projeto ler(long id);
}
