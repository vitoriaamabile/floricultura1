package model.dao;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.PedidoFlor;

public class PedidoFlorDAO {
    public ArrayList<PedidoFlor> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<PedidoFlor> lista = new ArrayList<>();
        try {
            stmt = con.prepareStatement("SELECT * FROM pedido_flor");
            rs = stmt.executeQuery();
            while(rs.next()) {
                PedidoFlor obj = new PedidoFlor();
                obj.setIdFlor(rs.getInt("id_flor"));
                obj.setIdPedido(rs.getInt("id_pedido"));
                obj.setQuantidade(rs.getInt("quantidade"));
                lista.add(obj);
            }
        } catch(SQLException ex) { JOptionPane.showMessageDialog(null, ex.getMessage()); }
        finally { Conexao.fecharConexao(con, stmt, rs); }
        return lista;
    }
    public void create(PedidoFlor obj) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "INSERT INTO pedido_flor(id_flor,id_pedido,quantidade) VALUES(?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, obj.getIdFlor());
            stmt.setInt(2, obj.getIdPedido());
            stmt.setInt(3, obj.getQuantidade());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso!");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha na operação: " + ex.getMessage());
        } finally { Conexao.fecharConexao(con, stmt); }
    }
    public void update(PedidoFlor obj) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "UPDATE pedido_flor SET quantidade = ? WHERE id_flor = ? AND id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, obj.getQuantidade());
            stmt.setInt(2, obj.getIdFlor());
            stmt.setInt(3, obj.getIdPedido());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso!");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha na operação: " + ex.getMessage());
        } finally { Conexao.fecharConexao(con, stmt); }
    }
    public void destroy(PedidoFlor obj) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "DELETE FROM pedido_flor WHERE id_flor = ? AND id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, obj.getIdFlor());
            stmt.setInt(2, obj.getIdPedido());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso!");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha na operação: " + ex.getMessage());
        } finally { Conexao.fecharConexao(con, stmt); }
    }
}
