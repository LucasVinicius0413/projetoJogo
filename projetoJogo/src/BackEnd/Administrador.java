package BackEnd;

/*Especializa o perfil gerencial herdando todas as suas propriedades e representando o usuário
 *com privilégios exclusivos para realizar operações sensíveis de plataforma, como importação de
 * vocábulos via CSV, extração de relatórios e moderação de contas
*/

public class Administrador extends Usuario {

    public Administrador(String login, String senha, String email) {
        super(login, senha, email);
    }

    @Override
    public String toString() {
        return "Administrador [" + super.toString() + "]";
    }
}