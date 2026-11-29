package ui;

import javax.swing.ImageIcon;

import BackEnd.PersistenciaCadastro;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;



public class TelaPadrao extends JFrame {
	
	private ImageIcon icone;
	private PainelLogin painelL;
	private PainelCadastro painelC;
	private PainelRecuperacao painelR;
	
	public TelaPadrao(String titulo) {
		
		painelL = new PainelLogin(this);
		painelC = new PainelCadastro(this);
		painelR = new PainelRecuperacao(this);
		
		this.icone = new ImageIcon("forca.png");
		setLayout(null);
		configurar(titulo);
		titulo();
		adicionarPaineis();
		setVisible(true);
		
		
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
	public void adicionarPaineis() {
		add(painelL);
		add(painelC);
		add(painelR);
	}
	
	public void visibilidadeLogin(boolean t) {
		painelL.setVisible(t);
	}
	public void visibilidadeCadastro(boolean t) {
		painelC.setVisible(t);
	}
	public void visibilidadeRecuperacao(boolean t) {
		painelR.setVisible(t);
	}
	
	public static void main(String[] args) {
		PersistenciaCadastro.Inicializar();
		TelaPadrao tela = new TelaPadrao("Forca Games");

	}

}
