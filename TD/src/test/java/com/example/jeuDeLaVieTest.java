package com.example;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * Tests unitaires pour la classe JeuDeLaVie
 */
public class jeuDeLaVieTest {

    // 1. Tests pour jeuDeLaVie()

    @Test
    public void shouldBe3x3() {
        // GIVEN (rien à préparer)

        // WHEN
        int[][] grille = JeuDeLaVie.jeuDeLaVie();

        // THEN
        assertNotNull(grille);
        assertEquals(3, grille.length);
        assertEquals(3, grille[0].length);
    }

    @Test
    public void shouldContainOnlyZerosAndOnes() {
        // GIVEN

        // WHEN
        int[][] grille = JeuDeLaVie.jeuDeLaVie();

        // THEN
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                boolean valeurValide = (grille[i][j] == 0 || grille[i][j] == 1);
                assertTrue("La cellule doit valoir 0 ou 1", valeurValide);
            }
        }
    }

    
    // 2. Tests pour compterVoisins()

    @Test
    public void shouldCountNeighborsForCenterCellWithoutCountingItself() {
        // GIVEN
        int[][] grille = {
            {1, 0, 1},
            {0, 1, 0},
            {1, 0, 0}
        };

        // WHEN
        int voisins = JeuDeLaVie.compterVoisins(grille, 1, 1);

        // THEN
        assertEquals(3, voisins);
    }

    @Test
    public void shouldCountNeighborsForCornerCellWithoutOutOfBounds() {
        // GIVEN
        int[][] grille = {
            {0, 1, 0},
            {1, 1, 0},
            {0, 0, 0}
        };

        // WHEN
        int voisinsCoinHautGauche = JeuDeLaVie.compterVoisins(grille, 0, 0);
        int voisinsCoinBasDroite = JeuDeLaVie.compterVoisins(grille, 2, 2);

        // THEN
        assertEquals(3, voisinsCoinHautGauche);
        assertEquals(1, voisinsCoinBasDroite);
    }

    @Test
    public void shouldCountNeighborsForEdgeCell() {
        // GIVEN
        int[][] grille = {
            {1, 0, 1},
            {0, 1, 0},
            {0, 0, 0}
        };

        // WHEN
        int voisinsBordHaut = JeuDeLaVie.compterVoisins(grille, 0, 1);

        // THEN
        assertEquals(3, voisinsBordHaut);
    }


    // 3. Tests pour generationSuivante()

    @Test
    public void shouldDieByUnderpopulation() {
        // GIVEN : cellule centrale vivante avec 1 seul voisin
        int[][] grille = {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 0}
        };

        // WHEN
        int[][] suivante = JeuDeLaVie.generationSuivante(grille);

        // THEN
        assertEquals(0, suivante[1][1]);
    }

    @Test
    public void shouldSurviveWithTwoOrThreeNeighbors() {
        // GIVEN : cellule centrale vivante avec 2 voisins
        int[][] grille = {
            {1, 0, 1},
            {0, 1, 0},
            {0, 0, 0}
        };

        // WHEN
        int[][] suivante = JeuDeLaVie.generationSuivante(grille);

        // THEN
        assertEquals(1, suivante[1][1]);
    }

    @Test
    public void shouldDieByOverpopulation() {
        // GIVEN : cellule centrale vivante avec 4 voisins
        int[][] grille = {
            {1, 0, 1},
            {0, 1, 0},
            {1, 0, 1}
        };

        // WHEN
        int[][] suivante = JeuDeLaVie.generationSuivante(grille);

        // THEN
        assertEquals(0, suivante[1][1]);
    }

    @Test
    public void shouldBeBornWithExactlyThreeNeighbors() {
        // GIVEN : cellule centrale morte avec 3 voisins
        int[][] grille = {
            {1, 0, 1},
            {0, 0, 0},
            {0, 1, 0}
        };

        // WHEN
        int[][] suivante = JeuDeLaVie.generationSuivante(grille);

        // THEN
        assertEquals(1, suivante[1][1]);
    }

    @Test
    public void shouldOscillateBlinkerPattern() {
        // GIVEN : un clignotant horizontal
        int[][] grilleHorizontale = {
            {0, 0, 0},
            {1, 1, 1},
            {0, 0, 0}
        };
        int[][] grilleVerticaleAttendue = {
            {0, 1, 0},
            {0, 1, 0},
            {0, 1, 0}
        };

        // WHEN
        int[][] suivante = JeuDeLaVie.generationSuivante(grilleHorizontale);

        // THEN
        assertArrayEquals(grilleVerticaleAttendue, suivante);
    }


    // 4. Tests pour grilleEstVide()

    @Test
    public void shouldReturnTrueWhenGridIsEmpty() {
        // GIVEN
        int[][] grilleVide = {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 0}
        };

        // WHEN
        boolean resultat = JeuDeLaVie.grilleEstVide(grilleVide);

        // THEN
        assertTrue(resultat);
    }

    @Test
    public void shouldReturnFalseWhenGridHasAtLeastOneLiveCell() {
        // GIVEN : une seule cellule vivante tout en bas à droite
        int[][] grilleNonVide = {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 1}
        };

        // WHEN
        boolean resultat = JeuDeLaVie.grilleEstVide(grilleNonVide);

        // THEN
        assertFalse(resultat);
    }
}
