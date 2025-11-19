
package br.edu.ifms.servico.servico.jaxws;

import br.edu.ifms.modelo.Projeto;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "adicionar", namespace = "http://servico.servico.ifms.edu.br/")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "adicionar", namespace = "http://servico.servico.ifms.edu.br/")
public class Adicionar {

    @XmlElement(name = "arg0", namespace = "")
    private Projeto arg0;

    /**
     * 
     * @return
     *     returns Projeto
     */
    public Projeto getArg0() {
        return this.arg0;
    }

    /**
     * 
     * @param arg0
     *     the value for the arg0 property
     */
    public void setArg0(Projeto arg0) {
        this.arg0 = arg0;
    }

}
