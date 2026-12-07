package model;

/** Contadores de UMA sessão de treino (uma rodada com uma estratégia). Alimenta o resumo(). */
public class Sessao {
    private final String estrategia;
    private int acertos;
    private int erros;
    private int pontos;
    private int tempoDosAcertos;

    public Sessao(String estrategia) { this.estrategia = estrategia; }

    public void registrar(boolean correta, int minutos, int pontosGanhos) {
        if (correta) {
            acertos++;
            tempoDosAcertos += minutos;
        } else {
            erros++;
        }
        pontos += pontosGanhos;
    }

    public String getEstrategia() { return estrategia; }
    public int getAcertos() { return acertos; }
    public int getErros() { return erros; }
    public int getPontos() { return pontos; }

    /** Tempo médio por acerto, em minutos (0 se não houve acertos). */
    public double tempoMedioDosAcertos() {
        return acertos == 0 ? 0 : (double) tempoDosAcertos / acertos;
    }
}
