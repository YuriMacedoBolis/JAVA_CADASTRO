package apresentacao;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import negocio.Fabricante;

public class VisaoVeiculo extends JFrame{

	private static final long serialVersionUID = 1L;
	
	
	private JLabel lblFabricante = new JLabel("Fabricante");
	private JComboBox<String> cboFabricante = new JComboBox<String>();
	
	
	private JLabel lblModelo = new JLabel("Modelo");
	private JTextField txtModelo = new JTextField();
	
	private JLabel lblCor = new JLabel("Cor");
	private JComboBox<String> cboCor = new JComboBox<String>();
	
	private JCheckBox chkTetoSolar = new JCheckBox("Teto Solar");
	
	private JButton btnGravar = new JButton("Salvar");
	private JButton btnLimpar = new JButton("Limpar");
	private JButton btnSair = new JButton("Sair");
	
	
	public static void main(String[] args) {
		new VisaoVeiculo().setVisible(true);
		
	}
	
	public VisaoVeiculo() {
		
		setTitle("Cadastro De Veículos");
		setSize(500,300);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		
		//configuração fabricante//
		
		lblFabricante.setBounds(10 , 20 , 200 , 25);
		add(lblFabricante);
		cboFabricante.setBounds(10,40,200,25);
		add(cboFabricante);
		cboFabricante.addItem("--Selecione o Fabricante--");
		try {
			for(Fabricante objFabricante : Fabricante.getTodos()) {
				cboFabricante.addItem(objFabricante.getNome());
			}
		}catch (Exception erro){
			JOptionPane.showMessageDialog(null, erro);
		}
		
		//Configuração do Modelo//
		lblModelo.setBounds(10,80,200,25);
		add(lblModelo);
		txtModelo.setBounds(10,100,365,20);
		add(txtModelo);
		
		
		//Configuração da Cor//
		lblCor.setBounds(10,130,200,25);
		add(lblCor);
		
		cboCor.setBounds(10,150,200,25);
		add(cboCor);
		cboCor.addItem("--SELECIONE A COR--");
		cboCor.addItem("BRANCO");
		cboCor.addItem("PRETO");
		cboCor.addItem("AMARELO");
		cboCor.addItem("VERMELHO");
		cboCor.addItem("AZUL");
		
		//configuração teto solar//
		chkTetoSolar.setBounds(10,180,200,30);
		add(chkTetoSolar);
		
		//configuração dos botões//
		btnGravar.setBounds(10,220 , 100 , 30);
		add(btnGravar);
		btnGravar.addActionListener(new ControladorGravar(cboFabricante , txtModelo , cboCor , chkTetoSolar));
		
		btnLimpar.setBounds(120,220,100,30);
		add(btnLimpar);
		btnLimpar.addActionListener(new ControladorLimpar(cboFabricante , txtModelo , cboCor , chkTetoSolar));
		
		btnSair.setBounds(230,220,100,30);
		add(btnSair);
		btnSair.addActionListener(new ControladorSair());
		
		
		
	}
	
}
