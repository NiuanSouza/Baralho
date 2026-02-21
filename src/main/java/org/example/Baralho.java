package org.example;
import org.example.Carta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {

    private List<Carta> cartas;

    public Baralho() {
        this.cartas = new ArrayList<>();
        gerarBaralho();
    }

    private void gerarBaralho() {
        String[] naipes = {"Copas", "Espadas", "Ouros", "Paus"};
        String[] valores = {"Ás", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Valete", "Dama", "Rei"};

        for (String naipe : naipes) {
            this.cartas.add(new Carta("Coringa", "Coringa"));
            for (String valor : valores) {
                this.cartas.add(new Carta(valor, naipe));
            }
        }
    }

    public void embaralhar() {
        int totalCartas = cartas.size();
        for (int i = 0; i < 1000; i++) {
            int pos1 = (int) (Math.random() * totalCartas);
            int pos2 = (int) (Math.random() * totalCartas);

            Carta temp = cartas.get(pos1);
            cartas.set(pos1, cartas.get(pos2));
            cartas.set(pos2, temp);
        }
    }

    public boolean hasCarta() {
        return !this.cartas.isEmpty();
    }
    public Carta distribuirCarta() {
        if (hasCarta()) {
            return cartas.remove(0);
        }
        return null;
    }

    public void imprimirBaralho() {
        for (Carta c : cartas) {
            System.out.println(c);
        }
        System.out.println("Total de cartas: " + cartas.size());
    }

}
