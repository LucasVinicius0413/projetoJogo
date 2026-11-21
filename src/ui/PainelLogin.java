package ui;


import java.awt.*;

import javax.swing.*;

public class PainelLogin extends JPanel {
	public PainelLogin(TelaPadrao tela) {
		setSize(500,600);
		setLocation(470,245);
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
		setLayout(null);	
		add(botaoVisibilidadeSenha());
		add(nomeLabel());
		add(botaoLogar());
		add(botaoCadastro());
		add(campoUsuario());
		add(campoSenha());
		add(labelUsuario());
		add(labelSenha());
		add(botaoEsqueci());
		

	}
	private JLabel nomeLabel() {
		JLabel nomeLogin = new JLabel("Login");
		nomeLogin.setBounds(200, 10, 300, 200);
		nomeLogin.setFont(new Font("Arial", Font.PLAIN, 40));
		return nomeLogin;
	}
	private JButton botaoLogar() {
		JButton botaoLogar = new JButton("Logar");
		botaoLogar.setFont(new Font("Arial", Font.PLAIN, 20));
		botaoLogar.setSize(150, 50);
		botaoLogar.setLocation(275,500);
		botaoLogar.setVisible(true);
		return botaoLogar;
	}
	private JButton botaoCadastro() {
		JButton botaoCadastro = new JButton("Cadastrar");
		botaoCadastro.setFont(new Font("Arial", Font.PLAIN, 20));
		botaoCadastro.setSize(150, 50);
		botaoCadastro.setLocation(75,500);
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
		JLabel usuario = new JLabel("Usuário:");
		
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
		
		botao.setVisible(true);
		return botao;
	}
	private JButton botaoVisibilidadeSenha() {
		JButton botao = new JButton();
		
		botao.setSize(30, 30);
		botao.setLocation(400, 300);
		botao.setVisible(true);
		
		
		return botao;
	}
}