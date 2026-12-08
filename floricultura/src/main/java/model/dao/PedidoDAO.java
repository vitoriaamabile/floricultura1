package model.dao;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Pedido;

public class PedidoDAO {
    public ArrayList<Pedido> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Pedido> lista = new ArrayList<>();
        try {
            stmt = con.prepareStatement("SELECT * FROM pedido");
            rs = stmt.executeQuery();
            while(rs.next()) {
                Pedido obj = new Pedido();
                obj.setId(rs.getInt("id_pedido"));
                obj.setData(rs.getDate("data"));
                obj.setValorTotal(rs.getDouble("valor_total"));
                obj.setIdCliente(rs.getInt("id_cliente"));
                obj.setIdFuncionario(rs.getInt("id_funcionario"));
                lista.add(obj);
            }
        } catch(SQLException ex) { JOptionPane.showMessageDialog(null, ex.getMessage()); }
        finally { Conexao.fecharConexao(con, stmt, rs); }
        return lista;
    }
    public void create(Pedido obj) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "INSERT INTO pedido(data,valor_total,id_cliente,id_funcionario) VALUES(?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setDate(1, obj.getData());
            stmt.setDouble(2, obj.getValorTotal());
            stmt.setInt(3, obj.getIdCliente());
            stmt.setInt(4, obj.getIdFuncionario());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso!");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha na operação: " + ex.getMessage());
        } finally { Conexao.fecharConexao(con, stmt); }
    }
    public void update(Pedido obj) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "UPDATE pedido SET data = ?, valor_total = ?, id_cliente = ?, id_funcionario = ? WHERE id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setDate(1, obj.getData());
            stmt.setDouble(2, obj.getValorTotal());
            stmt.setInt(3, obj.getIdCliente());
            stmt.setInt(4, obj.getIdFuncionario());
            stmt.setInt(5, obj.getId());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso!");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha na operação: " + ex.getMessage());
        } finally { Conexao.fecharConexao(con, stmt); }
    }
    public void destroy(Pedido obj) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "DELETE FROM pedido WHERE id_pedido = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, obj.getId());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso!");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha na operação: " + ex.getMessage());
        } finally { Conexao.fecharConexao(con, stmt); }
    }
}
