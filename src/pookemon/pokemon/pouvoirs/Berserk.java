package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même).
 * Pour le tour en cours, l'attaque de ce Pokémon est doublée.
 */
public class Berserk extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Berserk".
	 * Ce pouvoir n'est utilisable qu'une fois.
	 */
	public Berserk() {
		this.m_nom = "Berserk";
		this.m_util = Utilisation.ONCE;
		this.m_desc = " Son attaque ou celle d'un allié est doublée.";
	}

	/**
	 * Définit l'effet produit par le pouvoir.
	 * Cette méthode se répercute directement sur les points d'attaque et ne renvoie rien.
	 * Pour utiliser cette méthode, le joueur choisit un Pokemon, qui a un pouvoir en attribut,
	 * donc : pokemon1.getPouvoir().activerEffet(this, pokemon1); depuis la méthode exercerPouvoir() de Joueur
	 * @param pokemonCible : pokemon affecté
	 */
	@Override
	public void activerEffet(Pokemon pokemonCible) {

		pokemonCible.setValAttaque(pokemonCible.getValAttaque() * 2);
		System.out.println("L'attaque de " + pokemonCible.getNom() + " est doublée pour ce tour.");
	}
}
