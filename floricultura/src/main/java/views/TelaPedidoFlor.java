package views;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.bean.PedidoFlor;
import model.dao.PedidoFlorDAO;

public class TelaPedidoFlor extends JInternalFrame {
    private final javax.swing.JTextField txtIdFlor;
    private final javax.swing.JTextField txtIdPedido;
    private final javax.swing.JTextField txtQuantidade = new javax.swing.JTextField(15);
    private final DefaultTableModel modelo = new DefaultTableModel(new Object[] {"ID Flor","ID Pedido","Quantidade"},0);
    private final JTable tabela = new JTable(modelo);
    private final JButton btnSalvar = new JButton("Salvar"), btnEditar = new JButton("Editar"), btnExcluir = new JButton("Excluir"), btnLimpar = new JButton("Limpar");
    public TelaPedidoFlor() {
        super("Gerenciamento de PedidoFlor",true,true,true,true);
        this.txtIdPedido = new javax.swing.JTextField(15);
        this.txtIdFlor = new javax.swing.JTextField(15);
        initComponents(); preencherTabela(); limpar();
    }
    private void initComponents() {
        JPanel painel = new JPanel(new java.awt.GridLayout(0,2,5,5));
        painel.setBorder(BorderFactory.createTitledBorder("Formulario"));
        painel.add(new javax.swing.JLabel("ID Flor")); painel.add(txtIdFlor);
        painel.add(new javax.swing.JLabel("ID Pedido")); painel.add(txtIdPedido);
        painel.add(new javax.swing.JLabel("Quantidade")); painel.add(txtQuantidade);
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
    public void preencherTabela() { modelo.setRowCount(0); for(PedidoFlor obj : new PedidoFlorDAO().read()) modelo.addRow(new Object[] {obj.getIdFlor(),obj.getIdPedido(),obj.getQuantidade()}); }
    private void estado(boolean selecionado) { btnSalvar.setEnabled(!selecionado); btnEditar.setEnabled(selecionado); btnExcluir.setEnabled(selecionado); txtIdFlor.setEditable(!selecionado); txtIdPedido.setEditable(!selecionado); }
    public void limpar() { tabela.clearSelection(); txtIdFlor.setText(""); txtIdPedido.setText(""); txtQuantidade.setText(""); estado(false); }
    private void selecionar() { int linha=tabela.getSelectedRow();
        txtIdFlor.setText(String.valueOf(tabela.getValueAt(linha, 0)));
        txtIdPedido.setText(String.valueOf(tabela.getValueAt(linha, 1)));
        txtQuantidade.setText(String.valueOf(tabela.getValueAt(linha, 2)));
        estado(true);
    }
    private void executar(int acao) {
        try {
            PedidoFlor obj = new PedidoFlor();
            if(acao!=2) {
        obj.setIdFlor(Integer.parseInt(txtIdFlor.getText().trim()));
        obj.setIdPedido(Integer.parseInt(txtIdPedido.getText().trim()));
        obj.setQuantidade(Integer.parseInt(txtQuantidade.getText().trim()));
            }
            if(acao!=0) { int linha=tabela.getSelectedRow(); if(linha<0)return;
        obj.setIdFlor(((Number)tabela.getValueAt(linha,0)).intValue());
        obj.setIdPedido(((Number)tabela.getValueAt(linha,1)).intValue());
            }
            PedidoFlorDAO dao = new PedidoFlorDAO();
            if(acao==0) dao.create(obj); else if(acao==1) dao.update(obj); else if(JOptionPane.showConfirmDialog(this,"Confirma exclusão?","Excluir",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) dao.destroy(obj);
            preencherTabela(); limpar();
        } catch(RuntimeException ex) { JOptionPane.showMessageDialog(this,"Confira os dados: "+ex.getMessage()); }
    }
}
