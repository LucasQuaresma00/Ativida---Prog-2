package service;

import data.BancoProblemas;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import model.Problema;
import model.Sessao;
import strategy.EstrategiaTreino;

/**
 * CONTEXT do padrão Strategy.
 * Guarda UMA estratégia e delega a ela tudo que muda entre metodologias.
 * Não existe nenhum "if (nivelamento) ... else if (sprint)" aqui.
 * Também guarda o progresso (resolvidos, tentativas, pontos), que vale para qualquer estratégia.
 */
public class GerenciadorDeTreino {
    private final BancoProblemas banco;
    private final Set<Problema> resolvidos = new HashSet<>();
    private final Map<Problema, Integer> tentativas = new HashMap<>();
    private int pontuacaoTotal;
    private int ultimosPontos;
    private EstrategiaTreino estrategia;
    private Sessao sessaoAtual;

    public GerenciadorDeTreino(BancoProblemas banco) { this.banco = banco; }

    /** Troca a metodologia em tempo de execução. */
    public void setEstrategia(EstrategiaTreino estrategia) { this.estrategia = estrategia; }

    public EstrategiaTreino getEstrategia() { return estrategia; }

    /** Abre uma sessão e devolve os problemas escolhidos pela estratégia atual. */
    public List<Problema> iniciarSessao() {
        sessaoAtual = new Sessao(estrategia.getNome());
        return estrategia.selecionarProblemas(banco.listar(), resolvidos);
    }

    /** Corrige a resposta, pede os pontos à estratégia e registra. Devolve se estava correta. */
    public boolean registrarResposta(Problema problema, String resposta, int minutos) {
        boolean correta = problema.confere(resposta);                        
        int numero = tentativas.getOrDefault(problema, 0) + 1;
        ultimosPontos = estrategia.calcularPontos(correta, minutos, numero); 

        tentativas.put(problema, numero);
        if (correta) resolvidos.add(problema);
        pontuacaoTotal += ultimosPontos;
        sessaoAtual.registrar(correta, minutos, ultimosPontos);
        return correta;
    }

    /** Encerra a sessão e devolve o resumo no estilo da estratégia atual. */
    public String encerrarSessao() {
        String resumo = estrategia.resumo(sessaoAtual);
        sessaoAtual = null;
        return resumo;
    }

    public int getUltimosPontos() { return ultimosPontos; }
    public int getPontuacaoTotal() { return pontuacaoTotal; }
    public BancoProblemas getBanco() { return banco; }
}
