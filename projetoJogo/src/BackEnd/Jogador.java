package BackEnd;

/*Também herdeira de Usuario, modela o participante ativo do jogo armazenando suas métricas
 *individuais de desempenho, como a pontuação acumulada nos ranques solo e competitivo, além de
 *gerenciar o histórico de vocábulos já visualizados para garantir que o mesmo termo nunca seja
 *repetido para o mesmo usuário.
*/

import java.util.HashSet;
import java.util.Set;

import com.google.gson.annotations.Expose;



public class Jogador extends Usuario {
	
    private int pontosSolo;
    private int pontosCompetitivo;
    @Expose
    private Set<String> palavrasVistas; // Usar para comparar com as palavraas disponiveis para não haver repetição
    									//HashSet é uma lista que não permite palavras duplicadas, no geral, sua manipulação é bem parecida com ArrayList

    public Jogador() {
    	super();
    }
    
    public Jogador(String login, String senha, String email) {
        super(login, senha, email);
        this.pontosSolo = 0;
        this.pontosCompetitivo = 0;
        this.palavrasVistas = new HashSet<>(); 
    }

    public int getPontosSolo() {
        return pontosSolo;
    }

    public void adicionarPontosSolo(int pontos) {
        this.pontosSolo += pontos;
    }

    public int getPontosCompetitivo() {
        return pontosCompetitivo;
    }
    

    public void adicionarPontosCompetitivo(int pontos) {
        this.pontosCompetitivo += pontos;
    }

    public Set<String> getPalavrasVistas() {
        return palavrasVistas;
    }

    public boolean jaViuPalavra(String palavra) {
        return palavrasVistas.contains(palavra.toLowerCase());
    }

    public void registrarPalavraVista(String palavra) {
        palavrasVistas.add(palavra.toLowerCase());
    }
    

    @Override
    public String toString() {
        return "Jogador [" + super.toString() + " | Pontos Solo: " + pontosSolo + " | Pontos Competitivos: " + pontosCompetitivo + "]";
    }
}