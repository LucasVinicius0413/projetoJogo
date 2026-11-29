package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;



public class PainelRecuperacao extends JPanel{
	
	private TelaPadrao tela;
	public PainelRecuperacao(TelaPadrao tela){
		
		this.tela = tela;
		setSize(500,600);
		setLocation(470,245);
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
		setLayout(null);
		add(botaoCancelar());
		
	}
	private JButton botaoCancelar() {
		JButton botaoCancelar = new JButton("Cancelar");
		OuvinteCancelar ouvinte = new OuvinteCancelar();
		botaoCancelar.addActionListener(ouvinte);
		botaoCancelar.setFont(new Font("Arial", Font.PLAIN, 20));
		botaoCancelar.setSize(150, 35);
		botaoCancelar.setLocation(175,500);
		botaoCancelar.setVisible(true);
		return botaoCancelar;
	}
	private class OuvinteCancelar implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			setVisible(false);
			tela.visibilidadeLogin(true);
			tela.visibilidadeCadastro(false);
			
		}
	
	}
	
}
