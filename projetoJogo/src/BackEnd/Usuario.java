package BackEnd;

import com.google.gson.annotations.Expose;

/*Atua como uma superclasse abstrata responsável por consolidar e padronizar os atributos e comportamentos
comuns de identificação e segurança de todos os usuários do sistema, tais como login, senha, e-mail e o status
 de ativação da conta, além de prover métodos lógicos para igualdade e representação textual.
*/

public abstract class Usuario {

	@Expose
    private String login;
	@Expose
    private String senha;
	@Expose
    private String email;
	
    private boolean ativo; // true para ativo, false para inativo

    public Usuario(String login, String senha, String email) {
        this.login = login;
        this.senha = senha;
        this.email = email;
        this.ativo = true; // Conta nasce ativa por padrão
    }

    // Getters e Setters
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

   //Compara email e senha
    public boolean equals(Usuario obj) {
        if (this.equals(obj)) return true;
        if (obj == null || getClass() != obj.getClass()) {
        	return false;
        }
        Usuario usuario = (Usuario) obj;
        return login.equalsIgnoreCase(usuario.login) || email.equalsIgnoreCase(usuario.email);
    }

    @Override
    public String toString() {
        return "Login: " + login + " | E-mail: " + email + " | Status: " + (ativo ? "Ativo" : "Inativo");
    }

}