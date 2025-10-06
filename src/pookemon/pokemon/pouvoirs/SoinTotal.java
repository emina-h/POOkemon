package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même).
 * Celui-ci regagne toute sa vie.
 */
public class SoinTotal extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Soin total".
	 * Ce pouvoir n'est utilisable qu'une fois.
	 */
	public SoinTotal() {
		this.m_nom = "Soin total";
		this.m_util = Utilisation.ONCE;
		this.m_desc = " Choisit un Pokémon de son camp (ou lui-même). Celui-ci regagne toute sa vie.";
	}

	/**
	 * Définit l'effet produit par le pouvoir.
	 * Pour utiliser cette méthode, le joueur choisit un Pokemon, qui a un pouvoir en attribut,
	 * donc : pokemon1.getPouvoir().activerEffet(this, pokemon1); depuis la méthode exercerPouvoir() de Joueur
	 * @param pokemon : pokemon qui a le pouvoir activé
	 */
	@Override
	public void activerEffet(Pokemon pokemon) {
		pokemon.setPv(pokemon.getPvI());
		System.out.println(pokemon.getNom() + " a regagné tous ses points de vie.");
	}
}
