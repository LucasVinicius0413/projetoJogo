package ui;

import javax.swing.ImageIcon;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;



public class TelaPadrao extends JFrame {
	
	private ImageIcon icone;
	public TelaPadrao(String titulo) {
		this.icone = new ImageIcon("forca.png");
		setLayout(null);
		configurar(titulo);
		titulo();
		
	}
	
	private void configurar(String titulo) {
		setTitle(titulo);
		setIconImage(icone.getImage());
		setSize(1440, 990);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		//getContentPane().setBackground(Color.decode("#313131"));
		
	}
	
	private void titulo() {
		JLabel titulo = new JLabel("Jogo da Forca");
		titulo.setIcon(icone);
		titulo.setText("Jogo da Forca");
		titulo.setFont(new Font("Dialog", Font.PLAIN, 30));
		titulo.setForeground(Color.BLACK);
		titulo.setBounds(450,10,600,200);
		titulo.setVisible(true);
		add(titulo);
		
		
	}
	
	
	public static void main(String[] args) {
		
		TelaPadrao telafoda = new TelaPadrao("Forca games");
		telafoda.setVisible(true);
		PainelLogin painel = new PainelLogin(telafoda);
		telafoda.add(painel);
		painel.setVisible(true);
		
	}

}
