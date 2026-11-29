package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class PainelMenu extends JPanel{
	
	private TelaPadrao tela;
	
	public PainelMenu(TelaPadrao tela) {
		this.tela = tela;
		
		setSize(500, 600);
		setLocation(470, 245);
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
		setLayout(null);
		
		add(tituloLabel());
		add(botaoSolo());
		add(botaoCompetitivo());
		add(botaoRanking());
		add(botaoSair());
	}
	
	private JLabel tituloLabel() {
		JLabel titulo = new JLabel("Menu Principal");
		titulo.setBounds(115, 20, 300, 100);
		titulo.setFont(new Font("Arial", Font.PLAIN, 40));
		return titulo;
	}
	
	private JButton botaoSolo() {
		JButton botao = new JButton("Modo Solo");
		botao.setFont(new Font("Arial", Font.PLAIN, 22));
		botao.setSize(350, 55);
		botao.setLocation(75, 160);
		botao.addActionListener(new OuvinteSolo());
		botao.setVisible(true);
		return botao;
	}
	
	private JButton botaoCompetitivo() {
		JButton botao = new JButton("Modo Competitivo");
		botao.setFont(new Font("Arial", Font.PLAIN, 22));
		botao.setSize(350, 55);
		botao.setLocation(75, 240);
		botao.addActionListener(new OuvinteCompetitivo());
		botao.setVisible(true);
		return botao;
	}
	
	private JButton botaoRanking() {
		JButton botao = new JButton("Ranking");
		botao.setFont(new Font("Arial", Font.PLAIN, 22));
		botao.setSize(350, 55);
		botao.setLocation(75, 320);
		botao.addActionListener(new OuvinteRanking());
		botao.setVisible(true);
		return botao;
	}
	
	private JButton botaoSair() {
		JButton botao = new JButton("Sair da Conta");
		botao.setFont(new Font("Arial", Font.PLAIN, 18));
		botao.setSize(200, 40);
		botao.setLocation(150, 470);
		botao.addActionListener(new OuvinteSair());
		botao.setVisible(true);
		return botao;
	}
	
	// ouvintes dos botões
	
	private class OuvinteSolo implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			// qnd criar a tela do jogo solo, so troca a visibilidade aqui
			JOptionPane.showMessageDialog(null, "Iniciando Modo Solo...");
		}
	}
	
	private class OuvinteCompetitivo implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			// qnd criar a tela do competitivo, chama por aqui
			JOptionPane.showMessageDialog(null, "Iniciando Modo Competitivo...");
		}
	}
	
	private class OuvinteRanking implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			JOptionPane.showMessageDialog(null, "Tela de Ranking em construção!");
		}
	}
	
	private class OuvinteSair implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			setVisible(false);
			tela.visibilidadeLogin(true);
		}
	}
}



