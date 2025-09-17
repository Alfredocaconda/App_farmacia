/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Conexao.Conexao;
import Modal.M_Salario;
import Modal.M_View_Salario;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author ALFREDO CACONDA
 */
public class C_Salario {

    Conexao c = new Conexao();
    PreparedStatement ps;
    ResultSet rs;

    public void adicionarPagamento(M_Salario f) {
        String sql = "INSERT INTO salario VALUES (default,?,?,?,?,?,?,?)";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setInt(1, f.getCodigo_funcionario());
            ps.setDouble(2, f.getSalario_base());
            ps.setDouble(3, f.getDescontos());
            ps.setDouble(4, f.getHora_extra());
            ps.setDouble(5, f.getSalario_recebido());
            ps.setString(6, f.getMetodoPagamento());
            ps.setString(7, f.getPeriodo_pagamento());
            if (ps.executeUpdate() == 1) {
                c.mensagem("PAGAMENTO FEITO COM SUCESSO");
            } else {
                c.mensagem("ERRO NO PAGAMENTO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

    public String buscarChefe() {
        String nomeChefe = "Nome do chefe não disponível";
        String sql = "SELECT nome FROM funcionario WHERE cargo = 'gerente' LIMIT 1";

        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                nomeChefe = rs.getString("nome");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Erro ao buscar o chefe: " + e.getMessage());
        }

        return nomeChefe;
    }

    public ArrayList<M_View_Salario> listarPagamentos2(int pesquisar) {
        ArrayList<M_View_Salario> pagamentos = new ArrayList<>();
        String sql = "SELECT * FROM v_salario where  id_pagamento=" + pesquisar + " order by id_pagamento desc";
        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                M_View_Salario f = new M_View_Salario();
                f.setId_pagamento(rs.getInt("id_pagamento"));
                f.setNomef(rs.getString("nome"));
                f.setHora_extra(rs.getDouble("hora_extra"));
                f.setSalario_base(rs.getDouble("salario_base"));
                f.setDescontos(rs.getDouble("descontos"));
                f.setSalario_recebido(rs.getDouble("salario_recebido"));
                f.setMetodoPagamento(rs.getString("metodoPagamento"));
                f.setPeriodo_pagamento(rs.getString("periodo_pagamento"));
                f.setBilhete(rs.getString("bi"));
                f.setCargo(rs.getString("cargo"));
                pagamentos.add(f);
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
        return pagamentos;
    }

    public ArrayList<M_View_Salario> listarPagamentos(String pesquisar) {
        ArrayList<M_View_Salario> pagamentos = new ArrayList<>();
        String sql = "SELECT * FROM v_salario where  nome like '%" + pesquisar + "%' order by id_pagamento";
        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                M_View_Salario f = new M_View_Salario();
                f.setId_pagamento(rs.getInt("id_pagamento"));
                f.setNomef(rs.getString("nome"));
                f.setHora_extra(rs.getDouble("hora_extra"));
                f.setSalario_base(rs.getDouble("salario_base"));
                f.setDescontos(rs.getDouble("descontos"));
                f.setSalario_recebido(rs.getDouble("salario_recebido"));
                f.setMetodoPagamento(rs.getString("metodoPagamento"));
                f.setPeriodo_pagamento(rs.getString("periodo_pagamento"));
                f.setBilhete(rs.getString("bi"));
                f.setCargo(rs.getString("cargo"));
                pagamentos.add(f);
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
        return pagamentos;
    }

    public void atualizarPagamento(M_Salario f) {
        String sql = "UPDATE salario SET codigo_funcionario=?,"
                + "salario_base=?,descontos=?,hora_extra=?,"
                + "salario_recebido=?,metodoPagamento=?,"
                + "periodo_pagamento=? WHERE id_pagamento=?";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setInt(1, f.getCodigo_funcionario());
            ps.setDouble(2, f.getSalario_base());
            ps.setDouble(3, f.getDescontos());
            ps.setDouble(4, f.getHora_extra());
            ps.setDouble(5, f.getSalario_recebido());
            ps.setString(6, f.getMetodoPagamento());
            ps.setString(7, f.getPeriodo_pagamento());
            ps.setInt(8, f.getId_pagamento());
            if (ps.executeUpdate() == 1) {
                c.mensagem("PAGAMENTO ACTUALIZADO");
            } else {
                c.mensagem("ERRO NA ACTUALIZAÇÃO DO PAGAMENTO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

    public void excluirPagamento(M_Salario f) {
        String sql = "DELETE FROM salario WHERE id_pagamento=?";

        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setInt(1, f.getId_pagamento());
            if (ps.executeUpdate() == 1) {
                c.mensagem("PAGAMENTO ELIMINADO");
            } else {
                c.mensagem("ERRO AO ELIMINAR O PAGAMENTO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

}
