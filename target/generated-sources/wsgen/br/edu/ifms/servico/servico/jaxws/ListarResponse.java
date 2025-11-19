
package br.edu.ifms.servico.servico.jaxws;

import java.util.List;
import br.edu.ifms.modelo.Projeto;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "listarResponse", namespace = "http://servico.servico.ifms.edu.br/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "listarResponse", namespace = "http://servico.servico.ifms.edu.br/")
public class ListarResponse {

    @XmlElement(name = "return", namespace = "")
    private List<Projeto> _return;

    /**
     * 
     * @return
     *     returns List<Projeto>
     */
    public List<Projeto> getReturn() {
        return this._return;
    }

    /**
     * 
     * @param _return
     *     the value for the _return property
     */
    public void setReturn(List<Projeto> _return) {
        this._return = _return;
    }

}
