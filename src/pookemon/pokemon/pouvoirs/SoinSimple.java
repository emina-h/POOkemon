package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * le Pokémon choisit un Pokémon de son camp (éventuellement lui-même).
 * Celui-ci regagne 30 points de vie (mais ne peut pas dépasser son nombre
 * de points de vie initial). */
public class SoinSimple extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Soin simple".
	 * Ce pouvoir est utilisable à chaque tour.
	 */
	public SoinSimple() {
		this.m_nom = "Soin simple";
		this.m_util = Utilisation.MULT;
		this.m_desc = " Fait regagner 30 points de vie (sans dépasser les PV initiaux).";
	}

	/**
	 * Définit l'effet produit par le pouvoir.
	 * Pour utiliser cette méthode, le joueur choisit un Pokemon, qui a un pouvoir en attribut,
	 * donc : pokemon1.getPouvoir().activerEffet(this, pokemon1); depuis la méthode exercerPouvoir() de Joueur
	 * @param pokemon : pokemon qui a le pouvoir activé
	 */
	@Override
	public void activerEffet(Pokemon pokemon) {
		if ((pokemon.getPv() + 30) < pokemon.getPvI()) {
			pokemon.setPv(pokemon.getPv() + 30);
			System.out.println(pokemon.getNom() + " a regagné 30 points de vie.");
		} else {
			pokemon.setPv(pokemon.getPvI());
			System.out.println(pokemon.getNom() + " a regagné tous ses points de vie.");
		}
	}
}
