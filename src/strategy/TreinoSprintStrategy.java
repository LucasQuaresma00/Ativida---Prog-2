package strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Problema;
import java.util.Set;
import model.Sessao;

/** ConcreteStrategy: rapidez e precisão. Meta de 15 min; 250 pts se acertar de 1ª dentro da meta, senão 100. */
public class TreinoSprintStrategy implements EstrategiaTreino {
    private static final int META_MIN = 15;
    private static final int PONTOS_BONUS = 250;
    private static final int PONTOS_NORMAL = 100;
    private static final int MAX_PROBLEMAS = 5;

    public String getNome() { return "Treino Sprint"; }

    public String getDescricao() {
        return "Meta de 15 min por problema. 250 pts se acertar de primeira dentro da meta, senão 100 pts.";
    }

    public List<Problema> selecionarProblemas(List<Problema> banco, Set<Problema> resolvidos) {
        List<Problema> r = new ArrayList<>();
        for (Problema p : banco)
            if (!resolvidos.contains(p)) r.add(p);
        r.sort(Comparator.comparingInt(Problema::dificuldade).thenComparingInt(Problema::id));
        return r.size() > MAX_PROBLEMAS ? new ArrayList<>(r.subList(0, MAX_PROBLEMAS)) : r;
    }

    public String orientacao(Problema p) { return "Meta: " + META_MIN + " minutos. Acerte de primeira para o bônus!"; }

    public int calcularPontos(boolean correta, int tempoMinutos, int numeroTentativa) {
        if (!correta) return 0;
        boolean bonus = numeroTentativa == 1 && tempoMinutos <= META_MIN;
        return bonus ? PONTOS_BONUS : PONTOS_NORMAL;
    }

    public String resumo(Sessao s) {
        return String.format("Resolvidos: %d | Pontos: %d | Tempo médio por acerto: %.1f min (meta %d)",
                s.getAcertos(), s.getPontos(), s.tempoMedioDosAcertos(), META_MIN);
    }
}
