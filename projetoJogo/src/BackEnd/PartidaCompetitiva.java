package BackEnd;

//Representa um confronto direto entre dois jogadores (jogador1 e jogador2). A finalidade dela
//é controlar quem está na vez de jogar, acompanhar a pontuação de cada um naquele duelo e definir
//quem venceu (ou se houve empate) ao final.

public class PartidaCompetitiva extends Partida {
	private Jogador jogador1;
    private Jogador jogador2;
    private Jogador vezDeQuem; // guarda quem está com a vez naquele exato momento do duelo	
    private int pontos1;
    private int pontos2;

    public PartidaCompetitiva(Jogador jogador1, Jogador jogador2) {
        super("COMPETITIVA");
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.vezDeQuem = jogador1; // Vez definida para o jogador 1
        this.pontos1 = 0;
        this.pontos2 = 0;
    }

    public void registrarJogada(String letra, boolean acertou, int pontos) {
        adicionarLog(vezDeQuem.getLogin() + " jogou: " + letra);

        if (acertou) {
            if (vezDeQuem == jogador1) {
                pontos1 += pontos;
            } else {
                pontos2 += pontos;
            }
        } else {
            // Se errou, passa a vez para o outro
            if (vezDeQuem == jogador1) {
                vezDeQuem = jogador2;
            } else {
                vezDeQuem = jogador1;
            }
        }
    }

    public void finalizar() {
        jogador1.adicionarPontosCompetitivo(pontos1);
        jogador2.adicionarPontosCompetitivo(pontos2);

        if (pontos1 > pontos2) {
            setResultado("Vencedor: " + jogador1.getLogin());
        } else if (pontos2 > pontos1) {
            setResultado("Vencedor: " + jogador2.getLogin());
        } else {
            setResultado("Empate!");
        }
    }

    public Jogador getVezDeQuem() { return vezDeQuem; }
}
