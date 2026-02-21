package org.example;

public class Main {
    public static void main(String[] args) {
        Baralho meuBaralho = new Baralho();

        System.out.println("=== BARALHO RECÉM-CRIADO (ORDENADO) ===");
        meuBaralho.imprimirBaralho();

        System.out.println("\n--- Embaralhando... ---");
        meuBaralho.embaralhar();

        System.out.println("\n=== BARALHO APÓS EMBARALHAR ===");
        meuBaralho.imprimirBaralho();

        System.out.println("\n=== DISTRIBUINDO AS 5 PRIMEIRAS CARTAS ===");
        for (int i = 1; i <= 5; i++) {
            if (meuBaralho.hasCarta()) {
                Carta cartaComprada = meuBaralho.distribuirCarta();
                System.out.println("Jogador comprou: " + cartaComprada);
            }
        }

        System.out.println("\nCartas restantes no monte: " + (meuBaralho.hasCarta() ? "Sim" : "Não"));

    }
}