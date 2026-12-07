package strategy;

import java.util.List;
import java.util.Set;
import model.Problema;
import model.Sessao;

/**
 * STRATEGY — o contrato comum das metodologias de treino.
 * Cada método abaixo é um ponto onde as metodologias DIVERGEM.
 */
public interface EstrategiaTreino {

    String getNome();

    String getDescricao();

    /** Quais problemas entram na sessão (nunca devolve problemas já resolvidos). */
    List<Problema> selecionarProblemas(List<Problema> banco, Set<Problema> resolvidos);

    /** Texto de apoio mostrado junto ao problema (dica, meta de tempo...). */
    String orientacao(Problema problema);

    /** Quantos pontos vale uma tentativa. */
    int calcularPontos(boolean correta, int tempoMinutos, int numeroTentativa);

    /** Resumo final da sessão, no estilo da metodologia. */
    String resumo(Sessao sessao);
}
