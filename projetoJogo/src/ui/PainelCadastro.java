package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import BackEnd.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PainelCadastro extends JPanel{
	
	private TelaPadrao tela;
	private JTextField jtextUsuario;
	private JTextField jtextEmail;
	private JPasswordField jpassSenha;
	private JLabel erroVazio;
	private JLabel emailInvalido;
	private Pattern padraoEmail = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}");
	
	public PainelCadastro(TelaPadrao tela) {
		
		this.tela = tela;
		setSize(500,600);
		setLocation(470,245);
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
		setLayout(null);
		add(botaoCancelar());
		add(botaoCadastrar());
		add(labelUsuario());
		add(labelSenha());
		
		jtextUsuario = campoUsuario();
		add(jtextUsuario);
		jtextEmail = campoEmail();
		add(jtextEmail);
		jpassSenha = campoSenha();
		add(jpassSenha);
		add(labelEmail());
		add(nomeLabel());
		erroVazio = erroVazio();
		add(erroVazio);
		emailInvalido = erroEmailInvalido();
		add(emailInvalido);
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
	private JButton botaoCadastrar() {
		JButton botaoCadastrar = new JButton("Cadastrar");
		botaoCadastrar.setFont(new Font("Arial", Font.PLAIN, 20));
		botaoCadastrar.setSize(400, 50);
		botaoCadastrar.setLocation(50,425);
		OuvinteCadastro ouvinte = new OuvinteCadastro();
		botaoCadastrar.addActionListener(ouvinte);
		
		
		botaoCadastrar.setVisible(true);
		return botaoCadastrar;
	}
	private JTextField campoUsuario() {
		JTextField usuario = new JTextField();
		usuario.setLocation(50, 175);
		usuario.setSize(400,30);
		usuario.setVisible(true);
		return usuario;
	}
	
	private JLabel labelEmail() {
		JLabel email = new JLabel("Email:");
		
		email.setBounds(50,85, 300, 150);
		email.setFont(new Font("Arial", Font.PLAIN, 20));
		email.setVisible(true);
		return email;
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
	private JTextField campoEmail() {
		JTextField email = new JTextField();
		email.setSize(400,30);
		email.setLocation(50, 250);
		email.setVisible(true);
		return email;
	}
	private JLabel labelUsuario() {
		JLabel usuario = new JLabel("Usuario:");
		
		usuario.setBounds(50,210, 300, 50);
		usuario.setFont(new Font("Arial", Font.PLAIN, 20));
		usuario.setVisible(true);
		return usuario;
	}
	
	private JLabel nomeLabel() {
		JLabel nomeLogin = new JLabel("Cadastro");
		nomeLogin.setBounds(170, 10, 200, 200);
		nomeLogin.setFont(new Font("Arial", Font.PLAIN, 40));
		return nomeLogin;
	}
	private JLabel erroVazio(){
		JLabel erroVazio = new JLabel("Não deixar nenhum campo vazio");
		erroVazio.setBounds(250, 50, 200, 200);
		erroVazio.setVisible(false);
		return erroVazio;
	}
	private JLabel erroEmailInvalido() {
		JLabel emailInvalido = new JLabel("Email invalido");
		emailInvalido.setBounds(250, 50, 200, 200);
		emailInvalido.setVisible(false);
		return emailInvalido;
	}
	
	private class OuvinteCancelar implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			setVisible(false);
			tela.visibilidadeLogin(true);
			tela.visibilidadeRecuperacao(false);	
		}
	}
	
	private class OuvinteCadastro implements ActionListener{
		public void actionPerformed(ActionEvent e)  {
			erroVazio.setVisible(false);
			emailInvalido.setVisible(false);
			Matcher mat = padraoEmail.matcher(jtextEmail.getText());
			
			if (jtextUsuario.getText().isEmpty() ||  jtextEmail.getText().isEmpty() ||  jpassSenha.getPassword().length == 0) {
				erroVazio.setVisible(true);
				
			}else{
	            
				Jogador usuario = new Jogador( jtextEmail.getText(),String.valueOf(jpassSenha.getPassword()),jtextUsuario.getText());
				PersistenciaCadastro.Cadastrar(usuario);
				setVisible(false);
				tela.visibilidadeLogin(true);
				tela.visibilidadeRecuperacao(false);
				jtextUsuario.setText("");
				jtextEmail.setText("");
				jpassSenha.setText("");
				
			}
		}
	}
}
