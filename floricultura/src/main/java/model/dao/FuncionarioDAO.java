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
import model.bean.Funcionario;

/**
 *
 * @author Aluno
 */

public class FuncionarioDAO {
    public ArrayList<Funcionario> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Funcionario> listaFuncionarios = new ArrayList();

        try {
            String query = "SELECT * FROM funcionario";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while(rs.next()) {
                Funcionario c = new Funcionario();
                c.setId(rs.getInt("id_funcionario"));
                c.setNome(rs.getString("nome"));
                c.setCargo(rs.getString("cargo"));

                listaFuncionarios.add(c);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Funcionarios. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return listaFuncionarios;
    }

    public Funcionario read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM funcionario WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if(rs.next()) {
                Funcionario c = new Funcionario();
                c.setId(rs.getInt("id_funcionario"));
                c.setNome(rs.getString("nome"));
                c.setCargo(rs.getString("cargo"));

                return c;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Funcionario. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }
        public void create(Funcionario c) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO funcionario(nome, cargo) VALUES(?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCargo());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Funcionario cadastrada com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Funcionario. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void update(Funcionario c) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE funcionario SET nome = ?, cargo = ? WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCargo());
            stmt.setInt(3, c.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Funcionario atualizada com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Funcionario. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Funcionario c) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM funcionario WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Funcionario excluida com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Funcionario. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}

