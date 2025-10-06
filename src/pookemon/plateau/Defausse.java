package pookemon.plateau;

import pookemon.pokemon.Pokemon;
import java.util.ArrayList;

/**
 * Implémente la défausse d'un joueur, humain ou machine.
 */
public class Defausse {
	protected final ArrayList<Pokemon> m_pokemons;

	/**
	 * Constructeur, permet de créer une défausse contenant les Pokemons éliminés.
	 * Au début du jeu, la défausse est, bien entendu, vide - et on n'a pas vraiment besoin
	 * de connaître son contenu (bien que l'adversaire, lui, ait intérêt à le mémoriser.)
	 */
	public Defausse() { this.m_pokemons = new ArrayList<>(); }

	/**
     * Setter, permet d'ajouter une carte à la défausse du joueur.
     * @param pokemon : le Pokémon à défausser depuis le terrain.
     */
	public void setDefausse(Pokemon pokemon) { this.m_pokemons.add(pokemon); }
}
