import java.io.IOException;
import java.util.Scanner;

/**
 * Point d'entrée du programme de résolution de Sudoku.
 *
 * Le programme peut fonctionner de deux manières :
 *   - Avec un fichier texte passé en argument (ex: grilles-exemple/grille1.txt)
 *   - En saisie manuelle directement dans le terminal
 *
 * J'ai utilisé un try-with-resources pour le Scanner afin d'éviter
 * les fuites de ressources, et j'ai séparé les exceptions IOException
 * et NumberFormatException pour des messages d'erreur plus précis.
 */
public class Main {

    public static void main(String[] args) {

        // Je crée une nouvelle grille vide au démarrage
        SudokuGrid grid = new SudokuGrid();

        // Le try-with-resources ferme automatiquement le scanner à la fin, même en cas d'erreur
        try (Scanner scanner = new Scanner(System.in)) {

            // Si l'utilisateur a passé un nom de fichier en argument, je charge la grille depuis ce fichier
            // Sinon, je demande une saisie manuelle ligne par ligne
            if (args.length > 0) {
                grid.loadFromFile(args[0]);
            } else {
                grid.loadFromUserInput(scanner);
            }

            // Affichage de la grille telle qu'elle a été chargée, avant résolution
            System.out.println("Grille initiale :");
            grid.display();

            // Je crée un solveur et je tente de résoudre la grille
            SudokuSolver solver = new SudokuSolver();

            if (solver.solve(grid)) {
                // La grille a été modifiée directement par le solveur, je l'affiche
                System.out.println("\nGrille résolue :");
                grid.display();
            } else {
                // Aucune combinaison valide n'a été trouvée — grille invalide ou impossible
                System.out.println("Aucune solution trouvée.");
            }

        } catch (IOException e) {
            // Erreur lors de la lecture du fichier (fichier introuvable, format incorrect, etc.)
            System.err.println("Erreur de fichier : " + e.getMessage());

        } catch (NumberFormatException e) {
            // Une valeur non numérique a été détectée dans la grille lors du parsing
            System.err.println("Format de grille invalide.");
        }
    }
}
