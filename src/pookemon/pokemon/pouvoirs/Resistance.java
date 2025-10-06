package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même).
 * Jusqu'à la fin de la partie ou à la mort du Pokémon choisi,
 * à chaque attaque reçue celui-ci subit 10 dégâts de moins.
 */
public class Resistance extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Resistance".
	 * Ce pouvoir n'est utilisable qu'une fois.
	 */
	public Resistance() {
		this.m_nom = "Résistance";
		this.m_util = Utilisation.MULT;
		this.m_desc = " Subit 10 dégâts de moins face à toutes les attaques.";
	}

	/**
	 * Définit l'effet produit par le pouvoir.
	 * Cette méthode se répercute directement sur les points de vie et ne renvoie rien.
	 * Pour utiliser cette méthode, le joueur choisit un Pokemon, qui a un pouvoir en attribut,
	 * donc : pokemon1.getPouvoir().activerEffet(this, pokemon1); depuis la méthode exercerPouvoir() de Joueur
	 * @param pokemonCible : pokemon affecté
	 */
	@Override
	public void activerEffet(Pokemon pokemonCible) {
		pokemonCible.setPv(pokemonCible.getPv() + 10);
		System.out.println(pokemonCible.getNom() + " subira 10 dégâts de moins pendant toute sa vie.");
	}
}

