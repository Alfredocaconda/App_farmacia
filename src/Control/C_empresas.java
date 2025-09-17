/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Conexao.Conexao;
import Modal.M_empresas;
import Modal.V_M_empresas;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author ALFREDO CACONDA
 */
public class C_empresas {

    Conexao c = new Conexao();
    PreparedStatement ps;
    ResultSet rs;

    public void salvar(M_empresas f) {
        String sql = "INSERT INTO empresas VALUES (default,?,?,?, ?,?,?,?)";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setString(1, f.getNome());
            ps.setString(2, f.getNif());
            ps.setString(3, f.getBairro());
            ps.setString(4, f.getProvincia());
            ps.setInt(5, f.getContacto());
            ps.setString(6, f.getEmail());
            ps.setInt(7, f.getIdf());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

    public ArrayList<V_M_empresas> listar(String pesquisar) {
        ArrayList<V_M_empresas> pagamentos = new ArrayList<>();
        String sql = "SELECT * FROM v_empresas where nome like '%" + pesquisar + "%' or nif like '" + pesquisar + "%' "
                + " order by idempresa";

        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                V_M_empresas f = new V_M_empresas();
                f.setBairro(rs.getString("bairro"));
                f.setNome(rs.getString("nome"));
                f.setContacto(rs.getInt("contacto"));
                f.setNomef(rs.getString("nomef"));
                f.setIdempresa(rs.getInt("idempresa"));
                f.setEmail(rs.getString("email"));
                f.setNif(rs.getString("nif"));
                f.setProvincia(rs.getString("provincia"));
                f.setIdempresa(rs.getInt("idempresa"));
                pagamentos.add(f);
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
        return pagamentos;
    }
  
    public void atualizar(M_empresas f) {
        String sql = "UPDATE empresas SET nome=?,nif=?,bairro=?,provincia=?,contacto=?,email=?,idf=?"
                + " WHERE idempresa=?";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setString(1, f.getNome());
            ps.setString(2, f.getNif());
            ps.setString(3, f.getBairro());
            ps.setString(4, f.getProvincia());
            ps.setInt(5, f.getContacto());
            ps.setString(6, f.getEmail());
            ps.setInt(7, f.getIdf());
            ps.setInt(8, f.getIdempresa());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }

    public void excluir(V_M_empresas f) {
        String sql = "DELETE FROM empresas WHERE idempresa=?";

        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setInt(1, f.getIdempresa());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (SQLException e) {
            c.mensagem(e.getMessage());
        }
    }
}
