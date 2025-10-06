package pookemon.plateau;

import pookemon.pokemon.Pokemon;
import pookemon.pokemon.elements.*;

import java.io.FileNotFoundException;
import java.util.Stack;
import java.util.Random;

/** Implémente la pioche d'un joueur, qu'il soit humain ou machine.
 */
public class Pioche {
	private final Stack<Pokemon> m_pokemons;

	/**
	 * Constructeur, permet de créer une pioche avec des cartes Pokemon tirées aléatoirement.
	 * 21 Pokemons seront créés d'office ; 20 seulement seront utilisés, si le maître de cette pioche
	 * commence la partie.
	 */
	public Pioche() throws FileNotFoundException {
		Feu feu = new Feu();
		Eau eau = new Eau();
		Terre terre = new Terre();
		Air air = new Air();
		feu.setAvantageSur(air);
		air.setAvantageSur(terre);
		terre.setAvantageSur(eau);
		eau.setAvantageSur(feu);
		// création
		this.m_pokemons = new Stack<>();
		// remplissage
		Random rand = new Random();
		while (this.m_pokemons.size()<21) {

			Pokemon monPokemon = new Pokemon(rand.nextInt(0,63 ), feu, eau, terre, air);
			if (!contains(this.m_pokemons, monPokemon))
				this.m_pokemons.push(monPokemon);
		}
	}

	/**
     * Getter, permet de récupérer la pioche du joueur.
     * @return : au plus 20 ou 21 Pokemons que le joueur possède au moment de l'appel de la fonction.
     */
    public Stack<Pokemon> getStack() { return this.m_pokemons; }


	public static boolean contains(Stack<Pokemon> pioche, Pokemon cible) {

		for (Pokemon pokemon : pioche)
		{
			if (pokemon.getNom().compareTo(cible.getNom())==0) return true;
		}
		return false;
	}
}
