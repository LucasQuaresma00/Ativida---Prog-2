package demo;

import data.BancoProblemas;
import java.util.List;
import model.Problema;
import service.GerenciadorDeTreino;
import strategy.EstrategiaTreino;
import strategy.TreinoNivelamentoStrategy;
import strategy.TreinoSprintStrategy;

/**
 * Demonstração automática do padrão Strategy (não digita nada).
 * Parte 1: a MESMA resposta é avaliada por cada estratégia -> pontos diferentes.
 * Parte 2: UM gerenciador troca de estratégia em tempo de execução.
 * Executar: java -cp out demo.DemoStrategy
 */
public class DemoStrategy {

    public static void main(String[] args) {
        parte1MesmaTentativaEmCadaEstrategia();
        parte2TrocaEmTempoDeExecucao();
    }

    private static void parte1MesmaTentativaEmCadaEstrategia() {
        titulo("PARTE 1 - Mesma tentativa (Problema 1, resposta certa, 10 min, 1a tentativa)");
        List<EstrategiaTreino> todas = List.of(new TreinoNivelamentoStrategy(), new TreinoSprintStrategy());
        for (EstrategiaTreino e : todas) {
            GerenciadorDeTreino g = novoGerenciador();   
            g.setEstrategia(e);                           
            g.iniciarSessao();
            Problema p = g.getBanco().buscarPorId(1);
            boolean correta = g.registrarResposta(p, p.saidaEsperada(), 10);
            System.out.printf("%-24s -> %s | pontos=%3d%n", e.getNome(),
                    correta ? "AC" : "WA", g.getUltimosPontos());
        }
    }

    private static void parte2TrocaEmTempoDeExecucao() {
        titulo("PARTE 2 - Um gerenciador, duas estratégias em sequência");
        GerenciadorDeTreino g = novoGerenciador();

        // Sessão 1: Nivelamento (erro não custa pontos)
        abrir(g, new TreinoNivelamentoStrategy());
        responder(g, 1, certa(g, 1), 10);   
        responder(g, 4, "NAO NAO NAO", 5);  
        responder(g, 4, certa(g, 4), 8);    
        fechar(g);

        
        abrir(g, new TreinoSprintStrategy());
        responder(g, 7, certa(g, 7), 11);   
        responder(g, 2, "NAO NAO NAO NAO", 6); 
        responder(g, 2, certa(g, 2), 9);   
        responder(g, 5, certa(g, 5), 20);  
        fechar(g);

        System.out.println("\nPontuação final da equipe: " + g.getPontuacaoTotal());
    }

    private static GerenciadorDeTreino novoGerenciador() {
        return new GerenciadorDeTreino(new BancoProblemas());
    }

    private static void abrir(GerenciadorDeTreino g, EstrategiaTreino e) {
        g.setEstrategia(e); 
        System.out.println("\n>>> Sessão com: " + e.getNome());
        List<Problema> sel = g.iniciarSessao();
        StringBuilder ids = new StringBuilder();
        for (Problema p : sel) ids.append(p.id()).append(' ');
        System.out.println("    Problemas selecionados (ids): " + ids.toString().trim());
    }

    private static String certa(GerenciadorDeTreino g, int id) {
        return g.getBanco().buscarPorId(id).saidaEsperada();
    }

    private static void responder(GerenciadorDeTreino g, int id, String resposta, int min) {
        Problema p = g.getBanco().buscarPorId(id);
        boolean correta = g.registrarResposta(p, resposta, min);
        System.out.printf("    Problema %-2d %-3s %3d min -> pontos=%3d%n",
                id, correta ? "AC" : "WA", min, g.getUltimosPontos());
    }

    private static void fechar(GerenciadorDeTreino g) {
        System.out.println("    RESUMO: " + g.encerrarSessao());
    }

    private static void titulo(String s) {
        System.out.println("\n" + "=".repeat(72) + "\n" + s + "\n" + "=".repeat(72));
    }
}
