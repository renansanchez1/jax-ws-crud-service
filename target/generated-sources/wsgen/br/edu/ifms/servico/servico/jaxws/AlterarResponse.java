
package br.edu.ifms.servico.servico.jaxws;

import br.edu.ifms.modelo.Projeto;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "alterarResponse", namespace = "http://servico.servico.ifms.edu.br/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "alterarResponse", namespace = "http://servico.servico.ifms.edu.br/")
public class AlterarResponse {

    @XmlElement(name = "return", namespace = "")
    private Projeto _return;

    /**
     * 
     * @return
     *     returns Projeto
     */
    public Projeto getReturn() {
        return this._return;
    }

    /**
     * 
     * @param _return
     *     the value for the _return property
     */
    public void setReturn(Projeto _return) {
        this._return = _return;
    }

}
