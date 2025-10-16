package apresentacao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import negocio.Fabricante;
import negocio.Veiculo;

public class ControladorGravar implements ActionListener {

	private JComboBox<String> cboFabricante = null;
	private JTextField txtModelo = null;
	private JComboBox<String> cboCor = null;
	private JCheckBox chkTetoSolar = null;
	
	public ControladorGravar(JComboBox<String> cboFabricante, JTextField txtModelo, JComboBox<String> cboCor,
			JCheckBox chkTetoSolar) {
		super();
		this.cboFabricante = cboFabricante;
		this.txtModelo = txtModelo;
		this.cboCor = cboCor;
		this.chkTetoSolar = chkTetoSolar;
	}

	public void actionPerformed(ActionEvent e) {
		
		if (cboFabricante.getSelectedIndex()==0) {
			JOptionPane.showMessageDialog(null, "Fabricante Obrigatório");
			return;
		}
		
		if(txtModelo.getText().equals("")) {
			JOptionPane.showMessageDialog(null, "Modelo Obrigatório");
			return;
		}
		
		if(cboCor.getSelectedIndex()==0) {
			JOptionPane.showMessageDialog(null, "Cor Obrigatória");
			return;
		}
	
		Veiculo objVeiculo = new Veiculo();
		objVeiculo.setObjFabricante(new Fabricante(cboFabricante.getSelectedItem().toString()));
		objVeiculo.setModelo(txtModelo.getText());
		objVeiculo.setCor(cboCor.getSelectedItem().toString());
		objVeiculo.setTetoSolar(chkTetoSolar.isSelected());
		
		JOptionPane.showMessageDialog(null,
				"GRAVAÇÃO REALIZADA COM SUCESSO!\n\n"+
				"FABRICANTE:"+ objVeiculo.getObjFabricante().getNome()+"\n"+
				"Modelo:" + objVeiculo.getModelo()+"\n"+
				"COR:" + objVeiculo.getCor()+"\n"+
				"Teto Solar:"+ (objVeiculo.isTetoSolar()?"SIM" : "Não"));
	}
}
