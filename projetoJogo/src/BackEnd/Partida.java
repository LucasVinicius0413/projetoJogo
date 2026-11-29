package BackEnd;

/*serve como base abstrata para registrar todo o histórico operacional de uma rodada,
 *armazenando a data e hora de execução, o tipo de jogo, a lista de palavras utilizadas,
 *o resultado final e os logs detalhados de palpites, cujas especializações conduzem o fluxo
 * dinâmico tanto nas disputas individuais quanto nos confrontos competitivos de dois rounds.
  */

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Partida {
    private LocalDateTime dataHora;
    private String tipoPartida; // "SOLO" ou "COMPETITIVA"
    private List<String> palavrasUtilizadas;
    private String resultado;
    private List<String> logsPalpites; //Anota em ordem cronológica cada tentativa feita durante o jogo.

    public Partida(String tipoPartida) {
        this.dataHora = LocalDateTime.now();
        this.tipoPartida = tipoPartida;
        this.palavrasUtilizadas = new ArrayList<>();
        this.logsPalpites = new ArrayList<>();
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getTipoPartida() {
        return tipoPartida;
    }

    public List<String> getPalavrasUtilizadas() {
        return palavrasUtilizadas;
    }

    public void adicionarPalavra(String palavra) {
        this.palavrasUtilizadas.add(palavra);
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public List<String> getLogsPalpites() {
        return logsPalpites;
    }

    public void adicionarLog(String log) {
        this.logsPalpites.add(log);
    }

    @Override
    public String toString() {
        return "Partida [" + tipoPartida + "] em " + dataHora + " - Resultado: " + resultado;
    }
}
