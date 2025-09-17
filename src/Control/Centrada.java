/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Conexao.Conexao;
import Modal.Mentrada;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author TEODORO
 */
public class Centrada {

    private PreparedStatement ps;
    private ResultSet rs;
    Conexao c = new Conexao();

    public void salvar(Modal.Mentrada m) {
        String sql = "insert into entrada(preco,qtd,dataentrada,caducidade,idp ,idf,codigo_barra ) values(?,?,?,?,?,?,?)";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setString(1, m.getPreco());
            ps.setInt(2, m.getQuantidade());
            ps.setString(3, m.getDataEntrada());
            ps.setString(4, m.getCaducidade());
            ps.setString(5, m.getProduto());
            ps.setString(6, m.getFuncionario());
            ps.setString(7, m.getCodigo_barra());
            if (ps.executeUpdate() == 1) {
                c.mensagem("SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (Exception e) {
            c.mensagem("PRODUTO JÁ EXISTE NO STOCK , POR FAVOR ATUALIZAR A QUANTIDADE");
            c.mensagem(e.getMessage());
        }

    }

    public void atualizar(Modal.Mentrada m) {
        String sql = "update entrada set qtd=?,caducidade=?,dataentrada=?,preco=?,codigo_barra=? where ide=?";
        try {
            ps = c.conectar().prepareStatement(sql);

            ps.setInt(1, m.getQuantidade());
            ps.setString(3, m.getDataEntrada());
            ps.setString(2, m.getCaducidade());
            ps.setInt(6, m.getCodigo());
            ps.setString(4, m.getPreco());
             ps.setString(5, m.getCodigo_barra());
            if (ps.executeUpdate() == 1) {
                c.mensagem("ACTUALIZADO COM SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (Exception e) {
            c.mensagem(e.getMessage());
        }

    }
     public void atualizarquantidades(Modal.Mentrada m) {
        String sql = "update entrada set qtd=qtd+? where ide=?";
        try {
            ps = c.conectar().prepareStatement(sql);
            ps.setInt(1, m.getQuantidade());
            ps.setInt(2, m.getCodigo());
            if (ps.executeUpdate() == 1) {
                c.mensagem("QUANTIDADE AUMENTADA");
            } else {
                c.mensagem("ERRO AO AUMENTAR A QUANTIDADE");
            }
        } catch (Exception e) {
            c.mensagem(e.getMessage());
        }

    }
    public void atualizarquantidade_reduzir(String qtd, String idp) {
        String sql="update entrada set qtd=qtd-" + qtd + " where idp=?";
       
        try {
            ps = c.conectar().prepareStatement(sql);

            ps.setString(1, idp);

            // ps.setString(5, m.getFuncionario());
            if (ps.executeUpdate() == 1) {
                // c.mensagem("ACTUALIZADO COM SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (Exception e) {
            c.mensagem(e.getMessage());
        }

    }
    public void atualizarquantidade_aumentar(String qtd, String idp) {
        String sql= "update entrada set qtd=qtd+" + qtd + " where idp=?";
        try {
            ps = c.conectar().prepareStatement(sql);

            ps.setString(1, idp);

            // ps.setString(5, m.getFuncionario());
            if (ps.executeUpdate() == 1) {
                // c.mensagem("ACTUALIZADO COM SUCESSO");
            } else {
                c.mensagem("ERRO");
            }
        } catch (Exception e) {
            c.mensagem(e.getMessage());
        }

    }

    public ArrayList<Mentrada> pesquisar(String pesquisar) {
        ArrayList<Mentrada> dados = new ArrayList<>();
        String sql = "select *from VENTRADA where medicamento like '" + pesquisar + "%' order by codigo desc";
        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Mentrada d = new Mentrada();
                d.setPreco(rs.getString("preco"));
                d.setCodigo(rs.getInt("codigo"));
                d.setProduto(rs.getString("medicamento") + "/"+ rs.getString("DESCRICAO")+"/"+ rs.getString("CATEGORIA"));
                d.setQuantidade(rs.getInt("quantidade"));
                d.setCaducidade(rs.getString("caducidade"));
                d.setDataEntrada(rs.getString("datae"));
                d.setCodigo_barra(rs.getString("codigo_barra"));
                dados.add(d);
            }
        } catch (SQLException ex) {
            //informção se gerar erro com a abase de dados
            c.mensagem(ex.getMessage());
        }
        return dados;
    }

    
    public int caducado() {
      int dados =0;
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyyy/MM/dd");
    
        String sql = "select *from VENTRADA where caducidade<='" + s.format(d) + "'";
        try {
            ps = c.conectar().prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
               dados++;
            }
        } catch (SQLException ex) {
            //informção se gerar erro com a abase de dados
            c.mensagem(ex.getMessage());
        }
        return dados;
    }

}
