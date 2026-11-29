package BackEnd;

//Representa uma partida individual. A finalidade dessa classe é isolar o que é exclusivo do modo solo
//— como saber qual jogador está jogando, quantos erros ele cometeu, quantos pontos acumulou nessa sessão
//e quando a partida encerrou sem misturar com a competitiva.

public class PartidaSolo extends Partida {
    private Jogador jogador;
    private int tentativas;
    private int pontosDaPartida;

    public PartidaSolo(Jogador jogador, int tentativas) {
        super("SOLO"); // Avisa a classe mãe que é partida solo
        this.jogador = jogador;
        this.tentativas = tentativas;
        this.pontosDaPartida = 0;
    }

    public void registrarJogada(String letra, boolean acertou, int pontos) {
        if (acertou) {
            pontosDaPartida += pontos;
            adicionarLog("Acertou: " + letra);
        } else {
            tentativas--;
            adicionarLog("Errou: " + letra);
        }
    }

    public void finalizar(boolean venceu) {
        jogador.adicionarPontosSolo(pontosDaPartida);
        if (venceu) {
            setResultado("Vitória de " + jogador.getLogin());
        } else {
            setResultado("Derrota de " + jogador.getLogin());
        }
    }

    public Jogador getJogador() { return jogador; }
    public int getTentativas() { return tentativas; }
    public int getPontosDaPartida() { return pontosDaPartida; }
}