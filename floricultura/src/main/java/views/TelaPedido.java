package views;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.bean.Pedido;
import model.dao.PedidoDAO;

public class TelaPedido extends JInternalFrame {
    private javax.swing.JTextField txtData = new javax.swing.JTextField(15);
    private javax.swing.JTextField txtValorTotal = new javax.swing.JTextField(15);
    private javax.swing.JTextField txtIdCliente = new javax.swing.JTextField(15);
    private javax.swing.JTextField txtIdFuncionario = new javax.swing.JTextField(15);
    private final DefaultTableModel modelo = new DefaultTableModel(new Object[] {"ID","Data (AAAA-MM-DD)","Valor total","ID Cliente","ID Funcionário"},0);
    private final JTable tabela = new JTable(modelo);
    private final JButton btnSalvar = new JButton("Salvar"), btnEditar = new JButton("Editar"), btnExcluir = new JButton("Excluir"), btnLimpar = new JButton("Limpar");
    public TelaPedido() {
        super("Gerenciamento de Pedido",true,true,true,true);
        initComponents(); preencherTabela(); limpar();
    }
    private void initComponents() {
        JPanel painel = new JPanel(new java.awt.GridLayout(0,2,5,5));
        painel.setBorder(BorderFactory.createTitledBorder("Formulario"));
        painel.add(new javax.swing.JLabel("Data (AAAA-MM-DD)")); painel.add(txtData);
        painel.add(new javax.swing.JLabel("Valor total")); painel.add(txtValorTotal);
        painel.add(new javax.swing.JLabel("ID Cliente")); painel.add(txtIdCliente);
        painel.add(new javax.swing.JLabel("ID Funcionário")); painel.add(txtIdFuncionario);
        JPanel botoes = new JPanel();
        botoes.add(btnLimpar); botoes.add(btnSalvar); botoes.add(btnEditar); botoes.add(btnExcluir);
        JPanel topo = new JPanel(new java.awt.BorderLayout()); topo.add(painel); topo.add(botoes,java.awt.BorderLayout.SOUTH);
        add(topo,java.awt.BorderLayout.NORTH); add(new JScrollPane(tabela));
        tabela.setDefaultEditor(Object.class,null);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getSelectionModel().addListSelectionListener(e -> { if(!e.getValueIsAdjusting() && tabela.getSelectedRow()>=0) selecionar(); });
        btnLimpar.addActionListener(e -> limpar());
        btnSalvar.addActionListener(e -> executar(0)); btnEditar.addActionListener(e -> executar(1)); btnExcluir.addActionListener(e -> executar(2));
        setSize(570,410);
    }
    public void preencherTabela() { modelo.setRowCount(0); for(Pedido obj : new PedidoDAO().read()) modelo.addRow(new Object[] {obj.getId(),obj.getData(),obj.getValorTotal(),obj.getIdCliente(),obj.getIdFuncionario()}); }
    private void estado(boolean selecionado) { btnSalvar.setEnabled(!selecionado); btnEditar.setEnabled(selecionado); btnExcluir.setEnabled(selecionado);  }
    public void limpar() { tabela.clearSelection(); txtData.setText(""); txtValorTotal.setText(""); txtIdCliente.setText(""); txtIdFuncionario.setText(""); estado(false); }
    private void selecionar() { int linha=tabela.getSelectedRow();
        txtData.setText(String.valueOf(tabela.getValueAt(linha, 1)));
        txtValorTotal.setText(String.valueOf(tabela.getValueAt(linha, 2)));
        txtIdCliente.setText(String.valueOf(tabela.getValueAt(linha, 3)));
        txtIdFuncionario.setText(String.valueOf(tabela.getValueAt(linha, 4)));
        estado(true);
    }
    private void executar(int acao) {
        try {
            Pedido obj = new Pedido();
            if(acao!=2) {
        obj.setData(java.sql.Date.valueOf(txtData.getText().trim()));
        obj.setValorTotal(Double.parseDouble(txtValorTotal.getText().trim().replace(',', '.')));
        obj.setIdCliente(Integer.parseInt(txtIdCliente.getText().trim()));
        obj.setIdFuncionario(Integer.parseInt(txtIdFuncionario.getText().trim()));
            }
            if(acao!=0) { int linha=tabela.getSelectedRow(); if(linha<0)return;
        obj.setId(((Number)tabela.getValueAt(linha,0)).intValue());
            }
            PedidoDAO dao = new PedidoDAO();
            if(acao==0) dao.create(obj); else if(acao==1) dao.update(obj); else if(JOptionPane.showConfirmDialog(this,"Confirma exclusão?","Excluir",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) dao.destroy(obj);
            preencherTabela(); limpar();
        } catch(RuntimeException ex) { JOptionPane.showMessageDialog(this,"Confira os dados: "+ex.getMessage()); }
    }
}
