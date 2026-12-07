package main;

import data.BancoProblemas;
import java.util.List;
import java.util.Scanner;
import model.Problema;
import service.GerenciadorDeTreino;
import strategy.EstrategiaTreino;
import strategy.TreinoNivelamentoStrategy;
import strategy.TreinoSprintStrategy;

/** Interface de terminal. Só desenha e lê; nenhuma regra de pontuação mora aqui. */
public class Main {
    private static final String LINHA = "=".repeat(64);
    private static final String TRACO = "-".repeat(64);

    private static Scanner in;
    private static GerenciadorDeTreino gerenciador;
    private static final List<EstrategiaTreino> ESTRATEGIAS = List.of(
            new TreinoNivelamentoStrategy(),
            new TreinoSprintStrategy());

    public static void main(String[] args) {
        in = new Scanner(System.in);
        gerenciador = new GerenciadorDeTreino(new BancoProblemas());

        System.out.println(LINHA);
        System.out.println("  ARENA MARATONA - Treinamento de Programação Competitiva");
        System.out.println(LINHA);

        while (true) {
            System.out.println("\n1. Iniciar treinamento");
            System.out.println("2. Sair");
            String op = ler("Escolha: ");
            if (op == null || op.equals("2")) break;
            if (op.equals("1")) iniciarTreinamento();
            else System.out.println("Opção inválida.");
        }
        System.out.println("\nAté a próxima maratona!");
    }

    private static void iniciarTreinamento() {
        System.out.println("\nEstratégias disponíveis:");
        for (int i = 0; i < ESTRATEGIAS.size(); i++) {
            System.out.printf("%d. %s%n   %s%n", i + 1, ESTRATEGIAS.get(i).getNome(),
                    ESTRATEGIAS.get(i).getDescricao());
        }
        System.out.println("0. Voltar");
        String s = ler("Escolha: ");
        if (s == null) return;
        int idx;
        try { idx = Integer.parseInt(s); } catch (NumberFormatException e) { idx = -1; }
        if (idx == 0) return;
        if (idx < 1 || idx > ESTRATEGIAS.size()) { System.out.println("Opção inválida."); return; }

        // O ponto central do padrão Strategy: escolher a estratégia em tempo de execução.
        gerenciador.setEstrategia(ESTRATEGIAS.get(idx - 1));
        EstrategiaTreino est = gerenciador.getEstrategia();

        System.out.println("\n" + LINHA);
        System.out.println(" " + est.getNome().toUpperCase());
        System.out.println(LINHA);

        List<Problema> problemas = gerenciador.iniciarSessao();
        if (problemas.isEmpty()) {
            System.out.println("\nNenhum problema disponível para esta estratégia no momento.");
            gerenciador.encerrarSessao();
            return;
        }
        System.out.println(problemas.size() + " problema(s) selecionado(s).");

        for (Problema p : problemas) {
            if (!resolver(est, p)) break;
        }
        String resumo = gerenciador.encerrarSessao();
        System.out.println("\n" + LINHA);
        System.out.println(" RESUMO - " + est.getNome());
        System.out.println(LINHA);
        System.out.println(resumo);
        System.out.println("Pontuação total: " + gerenciador.getPontuacaoTotal());
    }

    /** Retorna false se o participante pediu para encerrar a sessão. */
    private static boolean resolver(EstrategiaTreino est, Problema p) {
        System.out.println("\n" + TRACO);
        System.out.printf("Problema %d - %s%n", p.id(), p.titulo());
        System.out.printf("Tema: %s | Dificuldade: %d%n", p.tema(), p.dificuldade());
        System.out.println(TRACO);
        System.out.println(p.enunciado());
        System.out.println("\nEntrada:\n  " + p.entrada().replace("\n", "\n  "));
        System.out.println("\n" + est.orientacao(p)); 

        while (true) {
            String resp = ler("\nSua resposta (ou 'pular' / 'sair'): ");
            if (resp == null || resp.equalsIgnoreCase("sair")) return false;
            if (resp.equalsIgnoreCase("pular")) { System.out.println("Problema pulado."); return true; }

            Integer minutos = lerMinutos();
            if (minutos == null) return false;

            boolean correta = gerenciador.registrarResposta(p, resp, minutos);
            if (correta) {
                System.out.println(">> AC (Accepted)  +" + gerenciador.getUltimosPontos() + " pontos");
                return true;
            }
            System.out.println(">> WA (Wrong Answer)");
            String de = ler("Tentar novamente? (s/n): ");
            if (de == null) return false;
            if (!de.equalsIgnoreCase("s")) return true;
        }
    }

    private static Integer lerMinutos() {
        while (true) {
            String s = ler("Tempo gasto (minutos): ");
            if (s == null) return null;
            try {
                int m = Integer.parseInt(s);
                if (m >= 0) return m;
            } catch (NumberFormatException ignored) { }
            System.out.println("Informe um número inteiro não negativo.");
        }
    }

    private static String ler(String prompt) {
        System.out.print(prompt);
        System.out.flush();
        if (!in.hasNextLine()) return null;
        return in.nextLine().trim();
    }
}
