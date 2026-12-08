/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Categoria;
import model.bean.Flor;

/**
 *
 * @author Aluno
 */

public class FlorDAO {
    public void create(Flor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO flor(nome, preco, id_categoria) VALUES(?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setDouble(2, f.getPreco());
            stmt.setInt(3, f.getCategoria().getId()); // Associação com a classe Categoria

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Flor cadastrada com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Flor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Flor> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Flor> listaFlores = new ArrayList();

        try {
            String query = "SELECT * FROM flor";
            stmt = con.prepareStatement(query);

            rs = stmt.executeQuery();

            while(rs.next()) {
                Flor f = new Flor();
                f.setId(rs.getInt("id_flor"));
                f.setNome(rs.getString("nome"));
                f.setPreco(rs.getDouble("preco"));

                // Definir o atributo da associação (fk)
                CategoriaDAO daoCategoria = new CategoriaDAO();
                Categoria c = daoCategoria.read(rs.getInt("id_categoria"));
                f.setCategoria(c);

                listaFlores.add(f);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Flores. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return listaFlores;
    }

    public Flor read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM flor WHERE id_flor = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()) {
                Flor f = new Flor();
                f.setId(rs.getInt("id_flor"));
                f.setNome(rs.getString("nome"));
                f.setPreco(rs.getDouble("preco"));

                // Definir o atributo da associação (fk)
                CategoriaDAO daoCategoria = new CategoriaDAO();
                Categoria c = daoCategoria.read(rs.getInt("id_categoria"));
                f.setCategoria(c);

                return f;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Flor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Flor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE flor "
                    + "SET nome = ?, preco = ?, id_categoria = ? "
                    + "WHERE id_flor = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setDouble(2, f.getPreco());
            stmt.setInt(3, f.getCategoria().getId());
            stmt.setInt(4, f.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Flor atualizada com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Flor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Flor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM flor WHERE id_flor = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, f.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Flor excluída com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Flor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}