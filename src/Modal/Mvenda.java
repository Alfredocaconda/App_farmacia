/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modal;

/**
 *
 * @author ALFREDO CACONDA
 */
public class Mvenda {

    private String codigo;
    private String quantidaderequerida;
    private String totalcompra;
    private String datavenda;
    private String fatura;
    private String tipo_pagamento;
    private String idfuncionario;
    private String idproduto;
    private M_empresas empresas;

    public String getTipo_pagamento() {
        return tipo_pagamento;
    }

    public void setTipo_pagamento(String tipo_pagamento) {
        this.tipo_pagamento = tipo_pagamento;
    }

    public M_empresas getEmpresas() {
        return empresas;
    }

    public void setEmpresas(M_empresas empresas) {
        this.empresas = empresas;
    }
    
    
    public String getFatura() {
        return fatura;
    }

    public void setFatura(String fatura) {
        this.fatura = fatura;
    }

   
    
    public String getIdfuncionario() {
        return idfuncionario;
    }

    public void setIdfuncionario(String idfuncionario) {
        this.idfuncionario = idfuncionario;
    }

    public String getIdproduto() {
        return idproduto;
    }

    public void setIdproduto(String idproduto) {
        this.idproduto = idproduto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getQuantidaderequerida() {
        return quantidaderequerida;
    }

    public void setQuantidaderequerida(String quantidaderequerida) {
        this.quantidaderequerida = quantidaderequerida;
    }

    public String getTotalcompra() {
        return totalcompra;
    }

    public void setTotalcompra(String totalcompra) {
        this.totalcompra = totalcompra;
    }

    public String getDatavenda() {
        return datavenda;
    }

    public void setDatavenda(String datavenda) {
        this.datavenda = datavenda;
    }

   }
