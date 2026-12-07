package data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Problema;

/** As 12 questões do treino (4 temas x 3 dificuldades). */
public class BancoProblemas {
    private final List<Problema> problemas = new ArrayList<>();

    public BancoProblemas() {
        // ---------- STRINGS ----------
        problemas.add(new Problema(1, "Frequência de letras", "Strings", 1,
            "Dada uma palavra em letras minúsculas, liste cada letra distinta em ordem alfabética,\n"
          + "seguida da quantidade de vezes que ela aparece. Formato: 'letra quantidade' separados por espaço.",
            "estrutura",
            "a 1 e 1 r 2 s 1 t 2 u 2",
            "Conte as ocorrências de cada letra e depois ordene alfabeticamente."));

        problemas.add(new Problema(2, "Palíndromo de frases", "Strings", 2,
            "Para cada frase, diga se ela é um palíndromo (SIM ou NAO). Ignore espaços, hífens e\n"
          + "diferença entre maiúsculas e minúsculas. Responda com os veredictos separados por espaço.",
            "Anotaram a data da maratona\nArena Maratona\nSocorram-me subi no onibus em Marrocos\nLuz da lua",
            "SIM NAO SIM NAO",
            "Remova tudo que não é letra, converta para minúsculas e compare com o inverso."));

        problemas.add(new Problema(3, "Maior sequência sem repetição", "Strings", 3,
            "Qual o tamanho do maior trecho contínuo (substring) da palavra em que nenhuma letra\n"
          + "aparece duas vezes?",
            "abcdbefgcah",
            "8",
            "Use uma janela deslizante: ao encontrar letra repetida, avance o início da janela."));

        // ---------- GRAFOS ----------
        problemas.add(new Problema(4, "Caminho entre cidades", "Grafos", 1,
            "Há 6 cidades (1 a 6) e estradas de mão dupla: 1-2, 2-3, 4-5, 5-6.\n"
          + "Para cada consulta (A,B), responda SIM se é possível ir de A até B, ou NAO caso contrário.\n"
          + "Responda separando os veredictos por espaço.",
            "Consultas: (1,3) (1,6) (4,6)",
            "SIM NAO SIM",
            "Duas cidades estão ligadas se pertencem ao mesmo grupo de cidades conectadas."));

        problemas.add(new Problema(5, "Componentes conexas", "Grafos", 2,
            "Um grafo tem 8 vértices (1 a 8) e as arestas abaixo. Quantas componentes conexas ele possui?\n"
          + "(Um vértice isolado também é uma componente.)",
            "Arestas: 1-2, 2-3, 3-1, 4-5, 6-7",
            "4",
            "Agrupe os vértices alcançáveis entre si; não esqueça do vértice 8."));

        problemas.add(new Problema(6, "Menor caminho", "Grafos", 3,
            "Em um grafo não direcionado ponderado com vértices 1 a 5, qual o custo do menor caminho\n"
          + "do vértice 1 ao vértice 5?",
            "Arestas (u-v:peso): 1-2:4, 1-3:1, 3-2:2, 2-4:5, 3-4:8, 4-5:3, 3-5:12",
            "11",
            "Algoritmo de Dijkstra: sempre expanda o vértice com menor distância conhecida."));

        // ---------- MATEMÁTICA ----------
        problemas.add(new Problema(7, "Números primos", "Matemática", 1,
            "Dos números abaixo, liste (em ordem, separados por espaço) apenas os que são primos.",
            "91 97 100 101 111 113 121 127",
            "97 101 113 127",
            "Teste a divisibilidade até a raiz quadrada. Cuidado: 91 = 7x13 e 111 = 3x37."));

        problemas.add(new Problema(8, "MDC e MMC", "Matemática", 2,
            "Calcule o MDC e o MMC dos três números abaixo. Responda no formato 'MDC MMC'.",
            "84 126 210",
            "42 1260",
            "Fatore os números em primos. MMC(a,b,c) = MMC(MMC(a,b),c)."));

        problemas.add(new Problema(9, "Sequência numérica", "Matemática", 3,
            "Uma sequência é definida por a1 = 1, a2 = 1 e a(n) = a(n-1) + 2*a(n-2) para n >= 3.\n"
          + "Qual o valor de a12?",
            "n = 12",
            "1365",
            "Calcule termo a termo: 1, 1, 3, 5, 11, ..."));

        // ---------- PROGRAMAÇÃO DINÂMICA ----------
        problemas.add(new Problema(10, "Problema da escada", "Programação Dinâmica", 1,
            "Uma escada tem N degraus. Em cada passo é possível subir 1 ou 2 degraus.\n"
          + "De quantas maneiras diferentes se chega ao topo?",
            "N = 8",
            "34",
            "formas(n) = formas(n-1) + formas(n-2), com formas(0) = formas(1) = 1."));

        problemas.add(new Problema(11, "Mochila simplificada", "Programação Dinâmica", 2,
            "Uma mochila suporta peso total 15. Cada item (peso, valor) pode ser levado no máximo uma vez.\n"
          + "Qual o maior valor total possível?",
            "Itens (peso,valor): (2,3) (3,4) (4,5) (5,8) (9,10)",
            "20",
            "dp[c] = melhor valor com capacidade c; percorra a capacidade de trás para frente."));

        problemas.add(new Problema(12, "Maior subsequência comum", "Programação Dinâmica", 3,
            "Qual o tamanho da maior subsequência comum (não precisa ser contígua) entre as duas palavras?",
            "ALGORITMO\nLOGARITMO",
            "7",
            "Tabela dp[i][j]: se as letras casam, 1 + dp[i-1][j-1]; senão, o maior entre dp[i-1][j] e dp[i][j-1]."));
    }

    public List<Problema> listar() {
        return Collections.unmodifiableList(problemas);
    }

    public Problema buscarPorId(int id) {
        for (Problema p : problemas) if (p.id() == id) return p;
        return null;
    }
}
