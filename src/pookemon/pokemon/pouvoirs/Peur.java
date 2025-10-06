package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * Le Pokémon choisit un Pokémon du camp adverse.
 * Jusqu'à la fin de la partie ou à la mort du Pokémon choisi,
 * les attaques de celui-ci infligent 10 dégats de moins.
 */
public class Peur extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Peur".
	 * Ce pouvoir n'est utilisable qu'une fois.
	 */
	public Peur() {
		this.m_nom = "Peur";
		this.m_util = Utilisation.MULT;
		this.m_desc = " Les attaques d'un adversaire infligent 10 dégats de moins.";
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
		pokemonCible.setValAttaque(pokemonCible.getValAttaque() - 10);
		System.out.println("Les attaques de " + pokemonCible.getNom() + " infligeront 10 dégâts de moins pendant toute sa vie.");
	}
}
