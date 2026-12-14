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

    public static int compterVoisins(int[][] grille, int x, int y) {
    int voisins = 0;
    for (int i = -1; i <= 1; i++) {
        for (int j = -1; j <= 1; j++) {
            // Ignorer la cellule centrale
            if (i == 0 && j == 0) continue;

            int voisinX = x + i;
            int voisinY = y + j;

            // Vérifier que l'on reste bien dans les limites de la grille
            if (voisinX >= 0 && voisinX < Lignes && voisinY >= 0 && voisinY < Colonnes) {
                voisins += grille[voisinX][voisinY];
            }
        }
    }
    return voisins;
    }

    public static int[][] generationSuivante(int[][] grille) {
        int[][] nouvelleGrille = new int[Lignes][Colonnes];

        for (int i = 0; i < Lignes; i++) {
            for (int j = 0; j < Colonnes; j++) {
                int voisins = compterVoisins(grille, i, j);

                if (grille[i][j] == 1) {
                    // Survie si 2 ou 3 voisins
                    nouvelleGrille[i][j] = (voisins == 2 || voisins == 3) ? 1 : 0;
                } else {
                    // Naissance si exactement 3 voisins
                    nouvelleGrille[i][j] = (voisins == 3) ? 1 : 0;
                }
            }
        }
        return nouvelleGrille;
    }

    public static void afficherGrille(int[][] grille) {
        for (int i = 0; i < Lignes; i++) {
            for (int j = 0; j < Colonnes; j++) {
                System.out.print(grille[i][j] == 1 ? "o " : ". ");
            }
            System.out.println();
        }
        System.out.println("----------------------------------------");
    }

    public static void main(String[] args) throws InterruptedException {
        int[][] grille = initialiserGrille();

        for (int gen = 1; gen <= 50; gen++) {
            System.out.println("Génération : " + gen);
            afficherGrille(grille);
            grille = generationSuivante(grille);
            Thread.sleep(1500); // Pause de 1500 ms entre chaque étape
        }
    }

}
