package ui;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import BackEnd.PersistenciaCadastro;

public class TelaPadrao extends JFrame {
	
	private ImageIcon icone;
	private PainelLogin painelL;
	private PainelCadastro painelC;
	private PainelRecuperacao painelR;
	private PainelMenu painelM; // Novo atributo para a tela inicial do jogo
	
	public TelaPadrao(String titulo) {
		painelL = new PainelLogin(this);
		painelC = new PainelCadastro(this);
		painelR = new PainelRecuperacao(this);
		painelM = new PainelMenu(this);
		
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
	}
	
	private void titulo() {
		JLabel titulo = new JLabel("Jogo da Forca");
		titulo.setIcon(icone);
		titulo.setText("Jogo da Forca");
		titulo.setFont(new Font("Dialog", Font.PLAIN, 30));
		titulo.setForeground(Color.BLACK);
		titulo.setBounds(450, 10, 600, 200);
		titulo.setVisible(true);
		add(titulo);
	}
	
	public void adicionarPaineis() {
		painelM.setVisible(false); // Começa escondido até o usuário logar ou cadastrar
		add(painelM);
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
	
	public void visibilidadeMenu(boolean t) {
		painelM.setVisible(t);
	}
	
	public static void main(String[] args) {
		PersistenciaCadastro.Inicializar();
		TelaPadrao tela = new TelaPadrao("Forca Games");
	}
}