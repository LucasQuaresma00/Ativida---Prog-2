package strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Problema;
import java.util.Set;
import model.Sessao;

/** ConcreteStrategy: fundamentos. Só dificuldade 1, com dica, 100 pts por acerto, erro não custa nada. */
public class TreinoNivelamentoStrategy implements EstrategiaTreino {
    private static final int PONTOS = 100;

    public String getNome() { return "Treino de Nivelamento"; }

    public String getDescricao() {
        return "Problemas de dificuldade 1, com dica. 100 pts por acerto, sem desconto por erro.";
    }

    public List<Problema> selecionarProblemas(List<Problema> banco, Set<Problema> resolvidos) {
        List<Problema> r = new ArrayList<>();
        for (Problema p : banco)
            if (p.dificuldade() == 1 && !resolvidos.contains(p)) r.add(p);
        r.sort(Comparator.comparingInt(Problema::id));
        return r;
    }

    public String orientacao(Problema p) { return "Dica: " + p.dica(); }

    public int calcularPontos(boolean correta, int tempoMinutos, int numeroTentativa) {
        return correta ? PONTOS : 0;
    }

    public String resumo(Sessao s) {
        return "Resolvidos: " + s.getAcertos() + " | Pontos: " + s.getPontos()
             + " | Erros (sem custo): " + s.getErros();
    }
}
