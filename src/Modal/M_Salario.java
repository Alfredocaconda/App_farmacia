/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modal;

import javax.swing.JOptionPane;

/**
 *
 * @author ALFREDO CACONDA
 */
public class M_Salario {

    private int id_pagamento;
    private int codigo_funcionario;
    private double salario_base;
    private double descontos;
    private double hora_extra;
    private double salario_recebido;
    private String metodoPagamento;
    private String periodo_pagamento;
   
    public int getId_pagamento() {
        return id_pagamento;
    }

    public void setId_pagamento(int id_pagamento) {
        this.id_pagamento = id_pagamento;
    }

    public int getCodigo_funcionario() {
        return codigo_funcionario;
    }

    public void setCodigo_funcionario(int codigo_funcionario) {
        this.codigo_funcionario = codigo_funcionario;
    }

    public double getSalario_base() {
        return salario_base;
    }

    public void setSalario_base(double salario_base) {
        this.salario_base = salario_base;
    }

    public double getDescontos() {
        return descontos;
    }

    public void setDescontos(double descontos) {
        this.descontos = descontos;
    }

    public double getHora_extra() {
        return hora_extra;
    }

    public void setHora_extra(double hora_extra) {
        this.hora_extra = hora_extra;
    }

    public double getSalario_recebido() {
        return salario_recebido;
    }

    public void setSalario_recebido(double salario_recebido) {
        this.salario_recebido = salario_recebido;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public String getPeriodo_pagamento() {
        return periodo_pagamento;
    }

    public void setPeriodo_pagamento(String periodo_pagamento) {
        this.periodo_pagamento = periodo_pagamento;
    }

    public void mensagem(String sms) {
        JOptionPane.showMessageDialog(null, sms);
    }
}
