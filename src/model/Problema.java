package model;

/** Uma questão do banco: enunciado, entrada, saída esperada e dica. Dados imutáveis. */
public record Problema(int id, String titulo, String tema, int dificuldade,
                       String enunciado, String entrada, String saidaEsperada, String dica) {

    /** Confere a resposta ignorando maiúsculas e espaços extras. Igual para todas as estratégias. */
    public boolean confere(String resposta) {
        return normalizar(resposta).equals(normalizar(saidaEsperada));
    }

    private static String normalizar(String texto) {
        if (texto == null) return "";
        return texto.trim().replaceAll("\\s+", " ").toLowerCase();
    }
}
