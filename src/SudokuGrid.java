import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Représente une grille de Sudoku 9x9.
 *
 * Cette classe gère :
 *   - Le stockage des valeurs (0 = case vide)
 *   - Le chargement depuis un fichier texte
 *   - La saisie manuelle avec validation des entrées
 *   - L'affichage formaté avec des bordures Unicode
 *
 * J'ai choisi de représenter les cases vides par 0 car c'est plus simple
 * à manipuler dans les algorithmes de résolution (tests arithmétiques directs).
 */
public class SudokuGrid {

    // La grille est un tableau 2D d'entiers : grid[ligne][colonne]
    // 0 = case vide, 1-9 = valeur remplie
    private int[][] grid;

    /**
     * Constructeur : initialise une grille 9x9 complètement vide.
     * Par défaut en Java, les entiers sont à 0, donc pas besoin de boucle d'initialisation.
     */
    public SudokuGrid() {
        grid = new int[9][9];
    }

    /**
     * Charge la grille depuis un fichier texte.
     *
     * Format attendu : 9 lignes de 9 chiffres séparés par des espaces.
     * Exemple : "5 3 0 0 7 0 0 0 0"
     *
     * J'utilise BufferedReader avec try-with-resources pour une lecture efficace
     * et une fermeture propre du fichier même en cas d'erreur.
     *
     * @param filename Chemin vers le fichier à lire
     * @throws IOException Si le fichier est introuvable, illisible ou mal formaté
     */
    public void loadFromFile(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int row = 0;

            while ((line = br.readLine()) != null && row < 9) {
                // Je découpe la ligne en tokens, en ignorant les espaces multiples
                String[] values = line.trim().split("\\s+");

                if (values.length != 9) {
                    throw new IOException("Format invalide : Chaque ligne doit contenir 9 chiffres.");
                }

                for (int col = 0; col < 9; col++) {
                    int num = Integer.parseInt(values[col]);

                    // Validation de la plage : seuls les chiffres 0 à 9 sont acceptés
                    if (num < 0 || num > 9) {
                        throw new IOException("Valeur invalide : Les chiffres doivent être entre 0 et 9.");
                    }

                    grid[row][col] = num;
                }
                row++;
            }

            // Je vérifie qu'on a bien lu les 9 lignes attendues
            if (row != 9) {
                throw new IOException("Format invalide : Le fichier doit contenir 9 lignes.");
            }
        }
    }

    /**
     * Permet à l'utilisateur de saisir la grille manuellement dans le terminal.
     *
     * J'ai ajouté une boucle de validation par ligne : si la saisie est incorrecte,
     * l'utilisateur peut corriger cette ligne sans tout recommencer depuis le début.
     * C'est une meilleure expérience que de crasher avec une exception.
     *
     * @param scanner Scanner pour lire les entrées utilisateur
     */
    public void loadFromUserInput(Scanner scanner) {
        System.out.println("Entrez les 9 lignes de la grille (valeurs séparées par des espaces) :");

        for (int row = 0; row < 9; row++) {
            boolean validInput = false;

            // Je redemande cette ligne tant que la saisie n'est pas valide
            while (!validInput) {
                System.out.print("Ligne " + (row + 1) + " : ");
                String[] values = scanner.nextLine().trim().split("\\s+");

                // Vérification du nombre de valeurs sur la ligne
                if (values.length != 9) {
                    System.out.println("Erreur : Chaque ligne doit contenir exactement 9 chiffres.");
                    continue;
                }

                try {
                    for (int col = 0; col < 9; col++) {
                        int num = Integer.parseInt(values[col]);

                        // Je rejette tout ce qui n'est pas entre 0 et 9
                        if (num < 0 || num > 9) {
                            throw new NumberFormatException();
                        }

                        grid[row][col] = num;
                    }
                    validInput = true; // Ligne valide, on passe à la suivante

                } catch (NumberFormatException e) {
                    System.out.println("Erreur : Veuillez entrer uniquement des chiffres entre 0 et 9.");
                }
            }
        }
    }

    /**
     * Affiche la grille avec des bordures Unicode pour un rendu lisible.
     *
     * J'affiche une séparation verticale tous les 3 colonnes et une séparation
     * horizontale tous les 3 lignes, pour bien visualiser les blocs 3x3 du Sudoku.
     * Les cases vides (0) sont affichées comme des espaces pour la clarté.
     */
    public void display() {
        System.out.println("┌─────────┬─────────┬─────────┐");

        for (int row = 0; row < 9; row++) {
            System.out.print("│");

            for (int col = 0; col < 9; col++) {
                // J'affiche un espace pour les cases vides (valeur 0)
                String value = (grid[row][col] == 0) ? " " : String.valueOf(grid[row][col]);
                System.out.print(" " + value + " ");

                // Séparation verticale après chaque bloc de 3 colonnes
                if ((col + 1) % 3 == 0) {
                    System.out.print("│");
                }
            }

            System.out.println();

            // Séparation horizontale après chaque bloc de 3 lignes (sauf la dernière)
            if ((row + 1) % 3 == 0 && row != 8) {
                System.out.println("├─────────┼─────────┼─────────┤");
            }
        }

        System.out.println("└─────────┴─────────┴─────────┘");
    }

    // --- Accesseurs ---
    // J'expose ces méthodes pour permettre au SudokuSolver de lire et modifier
    // la grille sans avoir accès direct au tableau (encapsulation)

    /**
     * Retourne la valeur d'une case à la position (row, col).
     */
    public int getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * Modifie la valeur d'une case à la position (row, col).
     * Utilisé par le solveur pour placer ou effacer des chiffres (backtracking).
     */
    public void setCell(int row, int col, int value) {
        grid[row][col] = value;
    }
}
