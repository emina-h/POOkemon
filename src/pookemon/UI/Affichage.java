package pookemon.UI;

import pookemon.plateau.Hand;
import pookemon.plateau.Terrain;
import pookemon.pokemon.Pokemon;

import java.util.ArrayList;

/** Se charge de l'affichage des éléments fixes de l'écran du jeu.
 */
public class Affichage {

	/**
	 * Affiche le message de bienvenue et la description du jeu, pour l'expliquer au joueur.
	 * Lève une exception si le jeu freeze où est interrompu.
	 * Met le jeu en 2s d'attente avant de vraiment commencer.
	 */
	public static void Demarrage() throws InterruptedException {
		System.out.print("\033[2J\033[H");
		System.out.println("\033[38;5;11m");
		System.out.println("  ;-.          ___,");
		System.out.println("  `.`\\_...._/`.-\"`");
		System.out.println("    \\        /      ,");
		System.out.println("    /()   () \\    .' `-._");
		System.out.println("  \033[38;5;1m |)\033[38;5;11m  .  \033[38;5;1m  ()\033[38;5;11m\\  /   _.'");
		System.out.println("   \\  -'-     ,; '. <");
		System.out.println("\033[38;5;11m    ;.__     ,;|   > \\    \033[38;5;13m     ********** BIENVENUE DANS POKEMON ! **********");
		System.out.println("\033[38;5;11m   / ,    / ,  |.-'.-'    \033[38;5;13m      Dans ce jeu, vous devez affronter l'ordinateur.");
		System.out.println("\033[38;5;11m  (_/    (_/ ,;|.<`     \033[38;5;13m        Objectif : éliminer tous les Pokémons de son adversaire.");
		System.out.println("\033[38;5;11m    \\    ,     ;-`      \033[38;5;13m       Le premier joueur possède une pioche de 20 Pokémons, le second de 21 Pokémons.");
		System.out.println("\033[38;5;11m     >   \\    /");
		System.out.println("\033[38;5;11m    (_,-'`> .'      \033[38;5;13m            A chaque tour, chaque joueur pioche jusqu'à avoir 5 Pokémons dans sa main, et place");
		System.out.println("\033[38;5;11m         (_,'          \033[38;5;13m              un Pokemon de sa main face visible sur chaque emplacement vide de son terrain.");
		System.out.println("                                     Il y a 3 emplacements par joueur sur le terrain.");
		System.out.println();
		System.out.println("                                Ensuite, le joueur peut attaquer une fois avec chacun des Pokémons de son terrain,");
		System.out.println("                                     dans l'ordre de son choix (en écrivant le nom du Pokémon).");
		System.out.println();
		System.out.println("								Les Pokemons ont des pouvoirs qui décuplent leur force ou diminuent celle de l'adversaire.");
		System.out.println("                                    Il suffit que le joueur leur dit de l'utiliser, au début de son tour.");
		System.out.println();
		System.out.println("""
                  	\033[1m  Il y a 4 éléments : la terre, l'eau, le feu et l'air :

                   	 - la terre a l'avantage sur l'eau
                    	- l'eau à l'avantage sur le feu
                		- le feu a l'avantage sur l'air
                		- l'air a l'avantage sur la terre.\033[0m\
                """);
		System.out.println();
		System.out.println("                   \033[38;5;13m             Le but du jeu est évidemment d'éliminer les Pokemons adverses.");
		System.out.println();
		System.out.println("                                Le premier à jouer sera déterminé aléatoirement...");
		System.out.print("                                               3..");
		Thread.sleep(500);
		System.out.print("                                                    2..");
		Thread.sleep(500);
		System.out.print("                                                         1!\n\033[0m");
	}

	/** Affiche les Pokemons du terrain du joueur humain, avec leurs noms et leurs caractériques.
	 * @param terrain : le terrain qu'on souhaite afficher
	 */
	public static void TerrainUtilisateur(Terrain terrain)
	{
		System.out.format("  *--------------------*    *--------------------*    *--------------------*\n");
		String formatTerrain = "  | %-18s |    | %-18s |    | %-18s |\n";

		ArrayList<String> place1 = terrain.emplacementToArray(0);
		ArrayList<String> place2 = terrain.emplacementToArray(1);
		ArrayList<String> place3 = terrain.emplacementToArray(2);

		int maxLines = Math.max(place1.size(), Math.max(place2.size(), place3.size()));

		for (int i = 0; i < maxLines; i++) {
			String line1 = (i < place1.size()) ? place1.get(i) : "";
			String line2 = (i < place2.size()) ? place2.get(i) : "";
			String line3 = (i < place3.size()) ? place3.get(i) : "";

			System.out.format(formatTerrain, line1, line2, line3);
		}
		System.out.format("  *--------------------*    *--------------------*    *--------------------*\n");
	}

	/** Affiche les Pokemons du terrain de l'ordinateur, avec leurs noms et leurs caractériques.
	 * @param terrain : le terrain qu'on souhaite afficher
	 */
	public static void TerrainOrdinateur(Terrain terrain)
	{
		String formatTerrain = "  | %-18s |    | %-18s |    | %-18s |\n";
		System.out.format("  *--------------------*    *--------------------*    *--------------------*\n");

		ArrayList<String> place1 = terrain.emplacementToArray(0);
		ArrayList<String> place2 = terrain.emplacementToArray(1);
		ArrayList<String> place3 = terrain.emplacementToArray(2);

		int maxLines = Math.max(place1.size(), Math.max(place2.size(), place3.size()));

		for (int i = maxLines-1; i >= 0; i--) {
			String line1 = (i < place1.size()) ? place1.get(i) : "";
			String line2 = (i < place2.size()) ? place2.get(i) : "";
			String line3 = (i < place3.size()) ? place3.get(i) : "";

			System.out.format(formatTerrain, line1, line2, line3);
		}
		System.out.format("  *--------------------*    *--------------------*    *--------------------*\n");
	}

	/**
	 * Affiche les deux terrains, l'un après l'autre.
	 * @param tOrdi : terrain de l'ordinateur
	 * @param tHumain : terrain du joueur humain
	 */
	public static void TerrainTotal(Terrain tOrdi, Terrain tHumain)
	{
		TerrainOrdinateur(tOrdi);
		System.out.println("\n");
		System.out.println("=======================================================================================");
		System.out.println("\n");
		TerrainUtilisateur(tHumain);
	}

	/** Affiche la main du joueur.
	 * À noter que cet affichage ne dépend pas de celui qui joue.
	 * @param hand : une main
	 */
	public static void afficherMain(Hand hand) {
		System.out.println("\nEn main : ");
		for (Pokemon pokemon : hand.getArray()) {
			System.out.println(pokemon);
		}
		System.out.println();
	}

	/** Affiche une invite à la saisie.
	 */
	public static void LigneDeCommande() {
		System.out.print("\n> ");
	}

	/** Affiche un message de fin du jeu.
	 */
	public static void GameOver() {
		System.out.println("			  \033[38;5;11m          ||=====================================||		                 ");
		System.out.println("                        ||                                     ||                        ");
		System.out.println("                        ||              GAME OVER              ||                        ");
		System.out.println("                        ||                                     ||                        ");
		System.out.println("                        ||=====================================||       \033[0m                 ");
	}
}
