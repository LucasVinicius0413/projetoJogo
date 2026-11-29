package ui;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import BackEnd.*;

public class PainelLogin extends JPanel {
	
	private TelaPadrao tela;
	private JButton botaoLogin;
	private JTextField campoUsuario;
	private JPasswordField campoSenha;
	private JLabel loginInvalido;
	
	public PainelLogin(TelaPadrao tela) {
		
		this.tela = tela;
		setSize(500,600);
		setLocation(470,245);
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
		setLayout(null);	
		add(nomeLabel());
		botaoLogin = botaoLogar();
		add(botaoLogin);
		add(botaoCadastro());
		campoUsuario = campoUsuario();
		add(campoUsuario);
		campoSenha = campoSenha();
		add(campoSenha);
		add(labelUsuario());
		add(labelSenha());
		add(botaoEsqueci());
		loginInvalido = loginInvalido();
		add(loginInvalido);
		

	}
	
	// criação dos pedaços da UI, separado para facilitar mudar individualmente
	
	private JLabel nomeLabel() {
		JLabel nomeLogin = new JLabel("Login");
		nomeLogin.setBounds(200, 10, 300, 200);
		nomeLogin.setFont(new Font("Arial", Font.PLAIN, 40));
		return nomeLogin;
	}
	private JButton botaoLogar() {
		JButton botaoLogar = new JButton("Login");
		botaoLogar.setFont(new Font("Arial", Font.PLAIN, 20));
		botaoLogar.setSize(400, 50);
		botaoLogar.setLocation(50,425);
		botaoLogar.setVisible(true);
		OuvinteBotaoLogin ouvinte = new OuvinteBotaoLogin();
		botaoLogar.addActionListener(ouvinte);
		return botaoLogar;
	}
	private JButton botaoCadastro() {
		JButton botaoCadastro = new JButton("Cadastrar");
		OuvinteBotaoCadastro ouvinte = new OuvinteBotaoCadastro();
		botaoCadastro.addActionListener(ouvinte);
		botaoCadastro.setFont(new Font("Arial", Font.PLAIN, 20));
		botaoCadastro.setSize(150, 35);
		botaoCadastro.setLocation(175,500);
		botaoCadastro.setVisible(true);
		return botaoCadastro;
	}
	
	private JTextField campoUsuario() {
		JTextField usuario = new JTextField();
		usuario.setLocation(50, 200);
		usuario.setSize(400,30);
		usuario.setVisible(true);
		return usuario;
	}
	
	private JLabel labelUsuario() {
		JLabel usuario = new JLabel("Usuario:");
		
		usuario.setBounds(50,85, 300, 200);
		usuario.setFont(new Font("Arial", Font.PLAIN, 20));
		usuario.setVisible(true);
		return usuario;
	}
	
	private JPasswordField campoSenha() {
		JPasswordField senha = new JPasswordField();
		senha.setLocation(50, 325);
		senha.setSize(400,30);
		senha.setVisible(true);
		return senha;
	}
	private JLabel labelSenha() {
		JLabel senha = new JLabel("Senha:");
		
		senha.setBounds(50,210, 300, 200);
		senha.setFont(new Font("Arial", Font.PLAIN, 20));
		senha.setVisible(true);
		return senha;
	}
	
	private JButton botaoEsqueci() {
		JButton botao = new JButton("Esqueci a Senha");
		botao.setFont(new Font("Arial", Font.BOLD, 10));
		botao.setForeground(Color.BLUE);
		botao.setSize(150, 100);
		botao.setBorderPainted(false);
		botao.setFocusPainted(false);
		botao.setContentAreaFilled(false);
		botao.setLocation(330, 260);
		OuvinteBotaoEsqueci ouvinte = new OuvinteBotaoEsqueci();
		botao.addActionListener(ouvinte);
		botao.setVisible(true);
		return botao;
	}
	private JLabel loginInvalido() {
		JLabel texto = new JLabel("Senha ou usuario Invalidos");
		texto.setBounds(250, 50, 200, 200);
		texto.setVisible(false);
		return texto;
	}
	
	//hora dos quarenta ouvintes
	
	private class OuvinteBotaoCadastro implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			setVisible(false);
			tela.visibilidadeRecuperacao(false);
			tela.visibilidadeCadastro(true);		
		}
	}
	private class OuvinteBotaoEsqueci implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			setVisible(false);
			tela.visibilidadeCadastro(false);	
			tela.visibilidadeRecuperacao(true);		
		}
	}
	private class OuvinteBotaoLogin implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			{
				loginInvalido.setVisible(false);
				try {
					Jogador conta = (Jogador) PersistenciaCadastro.getConta(campoUsuario.getText(), String.valueOf(campoSenha.getPassword()));
					PersistenciaCadastro.setContaLogada(conta);
				}catch(Exception ex) {
					loginInvalido.setVisible(true);
					ex.printStackTrace();
				}
			}
		}
	}
	

}