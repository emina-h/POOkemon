package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même).
 * Celui-ci regagne au début de chaque tour 10 points de vie
 * (mais ne peut pas dépasser son nombre de points de vie initial). */
public class SoinPermanent extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Soin permanent".
	 * Logiquement, ce pouvoir n'est utilisable qu'une fois.
	 */
	public SoinPermanent() {
		this.m_nom = "Soin permanent";
		this.m_util = Utilisation.ONCE;
		this.m_desc = " Regagne chaque tour 10 points de vie (sans dépasser les PV initiaux).";
	}

	/**
	 * Définit l'effet produit par le pouvoir.
	 * Pour utiliser cette méthode, le joueur choisit un Pokemon, qui a un pouvoir en attribut,
	 * donc : pokemon1.getPouvoir().activerEffet(this, pokemon1); depuis la méthode exercerPouvoir() de Joueur
	 * @param pokemon : pokemon qui a le pouvoir activé
	 */
	@Override
	public void activerEffet(Pokemon pokemon) {
        pokemon.setPv(Math.min(pokemon.getPv() + 10, pokemon.getPvI()));
		System.out.println(pokemon.getNom() + " a regagné 10 points de vie.");
	}
}
