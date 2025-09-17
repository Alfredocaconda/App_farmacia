/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Conexao.Conexao;
import Modal.M_necessidades;
import Modal.V_M_necessidades;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author ALFREDO CACONDA
 */
public class C_necessidades {

    Conexao c = new Conexao();
    PreparedStatement ps;
    ResultSet rs;

    public void salvar(M_necessidades f) {
        String sql = "INSERT INTO necessidades VALUES (default,?,?,?, ?,?)";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setString(1, f.getNome());
            ps.setString(2, f.getDescricao());
            ps.setString(3, f.getCategoria());
            ps.setInt(4, f.getQuantidade());
            ps.setInt(5, f.getFuncionarioId());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

    public ArrayList<V_M_necessidades> GERARlistar() {
        ArrayList<V_M_necessidades> pagamentos = new ArrayList<>();
        String sql = "SELECT * FROM v_necessidades ";

        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                V_M_necessidades f = new V_M_necessidades();
                f.setCategoria(rs.getString("categoria"));
                f.setNome(rs.getString("nome"));
                f.setDescricao(rs.getString("descricao"));
                f.setNomef(rs.getString("nomef"));
                f.setQuantidade(rs.getInt("quantidade"));
                f.setId_necessidades(rs.getInt("id_necessidades"));
                pagamentos.add(f);
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
        return pagamentos;
    }
    public ArrayList<V_M_necessidades> listar(String pesquisar) {
        ArrayList<V_M_necessidades> pagamentos = new ArrayList<>();
        String sql = "SELECT * FROM v_necessidades where  nome like '" + pesquisar + "%' order by id_necessidades desc";
        
        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                V_M_necessidades f = new V_M_necessidades();
                f.setCategoria(rs.getString("categoria"));
                f.setNome(rs.getString("nome"));
                f.setDescricao(rs.getString("descricao"));
                f.setNomef(rs.getString("nomef"));
                f.setQuantidade(rs.getInt("quantidade"));
                f.setId_necessidades(rs.getInt("id_necessidades"));
                pagamentos.add(f);
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
        return pagamentos;
    }

    public void atualizar(M_necessidades f) {
        String sql = "UPDATE necessidades SET nome=?,descricao=?,categoria=?,quantidade=?,id_funcionario=?"
                + " WHERE id_necessidades=?";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setString(1, f.getNome());
            ps.setString(2, f.getDescricao());
            ps.setString(3, f.getCategoria());
            ps.setInt(4, f.getQuantidade());
            ps.setInt(5, f.getFuncionarioId());
            ps.setInt(6, f.getId_necessidades());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

    public void excluir(M_necessidades f) {
        String sql = "DELETE FROM necessidades WHERE id_necessidades= ?";

        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setInt(1, f.getId_necessidades());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }
    public void excluir_tudo() {
        String sql = "TRUNCATE TABLE necessidades;";

        try {
            ps = c.conectar().prepareStatement(sql);
            if (ps.executeUpdate() == 1) {
                c.mensagem("ERRO");
            } else {
                c.mensagem("SUCESSO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

}
