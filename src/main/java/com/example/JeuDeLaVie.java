package com.example;
import java.util.Random;
import java.util.random;

public class JeuDeLaVie {
    private static int Lignes = 3;
    private static int Colonnes = 3;

    /*fonction jeu de la vie pour initialiser la grille*/
    private static int[][] jeuDeLaVie() {
        int[][] grille = new int[Lignes][Colonnes];
        Random rand = new Random();
        for (int i = 0; i < Lignes; i++) {
            for (int j = 0; j < Colonnes; j++) {
                grille[i][j] = (rand.nextDouble() < 0.3) ? 1 : 0;
                // génération de la première itération
            }
        }
        return grille;
    }
}
