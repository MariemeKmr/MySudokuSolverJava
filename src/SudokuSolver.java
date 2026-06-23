/**
 * Solveur de Sudoku basé sur l'algorithme de backtracking (retour sur trace).
 *
 * Principe de l'algorithme :
 *   1. Trouver la première case vide dans la grille
 *   2. Essayer les chiffres de 1 à 9 dans cette case
 *   3. Si un chiffre est valide (pas de conflit sur la ligne, la colonne ou le bloc), l'insérer
 *   4. Appeler récursivement solve() sur la grille modifiée
 *   5. Si la récursion échoue, effacer la case (backtracking) et essayer le chiffre suivant
 *   6. Si tous les chiffres ont été essayés sans succès, retourner false (impasse)
 *   7. Si aucune case vide ne reste, la grille est résolue → retourner true
 *
 * C'est une approche de force brute optimisée : on explore toutes les possibilités
 * valides sans explorer les chemins manifestement incorrects.
 *
 * J'ai aussi ajouté un compteur d'itérations pour observer la complexité de la résolution.
 */
public class SudokuSolver {

    // Compteur du nombre d'appels récursifs effectués pour résoudre la grille
    // Utile pour mesurer la difficulté d'une grille (plus il y a d'itérations, plus c'est complexe)
    private int iterations = 0;

    /**
     * Résout la grille en la modifiant directement (passage par référence en Java).
     *
     * @param grid La grille de Sudoku à résoudre
     * @return true si une solution a été trouvée, false sinon
     */
    public boolean solve(SudokuGrid grid) {
        // Étape 1 : Chercher la prochaine case vide
        int[] emptyCell = findEmptyCell(grid);

        // Si aucune case vide, toute la grille est remplie → résolution terminée
        if (emptyCell == null) {
            return true;
        }

        int row = emptyCell[0];
        int col = emptyCell[1];

        // Étape 2 : Essayer les chiffres de 1 à 9 dans cette case
        for (int num = 1; num <= 9; num++) {

            if (isValid(grid, row, col, num)) {
                // Le chiffre ne crée pas de conflit → je l'insère
                grid.setCell(row, col, num);
                iterations++;

                // Étape 3 : Appel récursif pour continuer la résolution
                if (solve(grid)) {
                    return true; // La solution complète a été trouvée
                }

                // Étape 4 : La récursion a échoué → backtracking, je remets la case à vide
                grid.setCell(row, col, 0);
            }
        }

        // Aucun chiffre de 1 à 9 n'est valide ici → impasse, on remonte
        return false;
    }

    /**
     * Parcourt la grille de gauche à droite et de haut en bas pour trouver
     * la première case vide (valeur 0).
     *
     * @param grid La grille à parcourir
     * @return Un tableau [row, col] représentant la position de la case vide,
     *         ou null si toutes les cases sont remplies
     */
    private int[] findEmptyCell(SudokuGrid grid) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid.getCell(row, col) == 0) {
                    return new int[]{row, col};
                }
            }
        }
        return null; // Grille complète, aucune case vide
    }

    /**
     * Vérifie si le chiffre num peut être placé à la position (row, col)
     * sans violer les règles du Sudoku.
     *
     * Les trois règles à vérifier :
     *   1. Le chiffre n'apparaît pas déjà sur la même ligne
     *   2. Le chiffre n'apparaît pas déjà sur la même colonne
     *   3. Le chiffre n'apparaît pas déjà dans le bloc 3x3 correspondant
     *
     * @param grid La grille à vérifier
     * @param row  Ligne de la case cible
     * @param col  Colonne de la case cible
     * @param num  Chiffre à tester (1-9)
     * @return true si le placement est valide, false sinon
     */
    private boolean isValid(SudokuGrid grid, int row, int col, int num) {

        // Vérification de la ligne et de la colonne en un seul passage
        for (int i = 0; i < 9; i++) {
            if (grid.getCell(row, i) == num) return false; // Conflit sur la ligne
            if (grid.getCell(i, col) == num) return false; // Conflit sur la colonne
        }

        // Calcul de la case de départ du bloc 3x3 contenant (row, col)
        // Ex : pour row=4, startRow = 4 - (4%3) = 4 - 1 = 3
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        // Vérification des 9 cases du bloc 3x3
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid.getCell(startRow + i, startCol + j) == num) {
                    return false; // Conflit dans le bloc
                }
            }
        }

        return true; // Aucun conflit détecté, le placement est valide
    }

    /**
     * Retourne le nombre total d'itérations (appels récursifs) effectués.
     * Permet de mesurer la complexité de la résolution d'une grille donnée.
     */
    public int getIterations() {
        return iterations;
    }
}
