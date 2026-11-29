package BackEnd;

/*Encapsula o vocabulário da plataforma unindo em uma única estrutura o texto da palavra,
 *seu respectivo nível de dificuldade e dica cadastrada, disponibilizando regras de negócio
 * próprias para o cálculo de pontuação base com base no comprimento e multiplicadores de dificuldade.
*/

public class Palavra {
    private String texto;
    private int nivelDificuldade; // 0: Fácil, 1: Médio, 2: Difícil
    private String dica;

    public Palavra(String texto, int nivelDificuldade, String dica) {
        this.texto = texto.toLowerCase().trim(); // Padroniza para evitar duplicadas por maiúsculas/minúsculas
        this.nivelDificuldade = nivelDificuldade;
        this.dica = dica;
    }

    // Getters e Setters
    public String getTexto() {
        return texto;
    }

    public int getNivelDificuldade() {
        return nivelDificuldade;
    }

    public String getDica() {
        return dica;
    }

    /**
     * Cálculo dos pontos base da palavra.
     * Pontos pelo tamanho da palavra.
     * Multiplicador pela dificuldade (Fácil x1.0, Médio x1.5, Difícil x2.0).
     */
    public int calcularPontosBase() {
        int tamanho = texto.length(); //Separa o tamanho da palavra para o calculo
        int pontosTamanho = 0;

        if (tamanho >= 3 && tamanho <= 4) pontosTamanho = 100;
        else if (tamanho >= 5 && tamanho <= 6) pontosTamanho = 150;
        else if (tamanho >= 7 && tamanho <= 8) pontosTamanho = 200;
        else if (tamanho >= 9) pontosTamanho = 300;

        // Multiplicador de acordo com a dificuldade (Fácil x1.0, Médio x1.5, Difícil x2.0)
        double multiplicador = 1.0;
        if (nivelDificuldade == 1) multiplicador = 1.5;
        else if (nivelDificuldade == 2) multiplicador = 2.0;

        return (int) (pontosTamanho * multiplicador);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false; //Compara se as classes são iguais ou é nula
        
        Palavra outra = (Palavra) obj; //Transforma o obj (Que pode ser de qualquer outra classe) em Palavra para testar
        return texto.equalsIgnoreCase(outra.texto); // Compara se a palavra é igual
    }

    @Override
    public String toString() {
        return texto + " (Dificuldade: " + nivelDificuldade + " - Dica: " + dica + ")";
    }
}