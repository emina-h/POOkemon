package pookemon.pokemon.pouvoirs;

import pookemon.joueurs.*;
import pookemon.pokemon.*;

/**
 * Chaque Pokémon de son camp regagne 10 points de vie.
 */
public class SoinDeZone extends Pouvoir {
	/**
	 * Constructeur, permet de créer une instance de "Soin de zone".
	 * Ce pouvoir est réutilisable à chaque tour.
	 */
	public SoinDeZone() {
		this.m_nom = "Soin de zone";
		this.m_util = Utilisation.ONCE;
		this.m_desc = " Chaque Pokémon de son camp regagne 10 points de vie.";
	}

	/**
	 * Définit l'effet produit par le pouvoir.
	 * Cette méthode se répercute directement sur les points de vie et ne renvoie rien.
	 * Pour utiliser cette méthode, le joueur choisit un Pokemon, qui a un pouvoir en attribut,
	 * donc : pokemon1.getPouvoir().activerEffet(this, pokemon1); depuis la méthode exercerPouvoir() de Joueur
	 * @param ignoredCible : pokemon qui a le pouvoir activé
	 */
	public void activerEffet(Joueur joueur, Pokemon ignoredCible) {
		for (int i = 0; i < 3; i++) {
			Pokemon pokemonAffecte = joueur.getTerrain().getOccupant(i);
			if (pokemonAffecte!=null){
				pokemonAffecte.setPv(pokemonAffecte.getPv() + 10);
				System.out.println(pokemonAffecte.getNom() + " a regagné 10 points de vie.");
			}
		}
	}

	@Override
	public void activerEffet(Pokemon pokemonCible) {

	}
}
