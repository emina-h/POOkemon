package pookemon.plateau;

import pookemon.pokemon.Pokemon;
import java.util.ArrayList;

/**
 * Implémente la main d'un joueur, humain ou machine.
 */
public class Hand {
	private final ArrayList<Pokemon> m_pokemons;

	/**
	 * Constructeur, permet de créer une main de cartes.
	 * Vide, la main sera remplie dans la classe Joueur.
	 */
	public Hand(){
		// création de la main vide (elle sera remplie dans la classe Joueur)
		this.m_pokemons = new ArrayList<>();
	}

	/**
	 * Getter, permet de sélectionner un Pokemon qu'on a en main.
	 * @param index : indice de la carte, de 0 à 4
	 * @return : Pokemon se trouvant à l'endroit indiqué
	 */
	public Pokemon getPokemon(int index) {
		if (index < 0 || index > 4) {
            throw new IllegalArgumentException("Erreur : on ne peut avoir qu'entre 0 et 5 cartes en main.\n");
        }
        return this.m_pokemons.get(index);
	}

	/**
	 * Setter, permet de rajouter une carte (à condition que la main ne soit pas pleine).
	 * @param pokemon : nouvelle carte Pokemon qui sera rajoutée à la main
	 */
    public void setPokemon(Pokemon pokemon) {
		if (this.m_pokemons.size() < 6) {
			this.m_pokemons.add(pokemon);
		}
    }

    /**
     * Permet de retirer un Pokemon de la main.
     * @param index : numéro/indice du Pokemon qu'on retire
     */
    public void retirerPokemon(int index) {
		if (index >= 0 && index < this.m_pokemons.size()) {
			if (this.m_pokemons.get(index) != null) {
				this.m_pokemons.remove(index);
			}
		}
    }

    /**
     * Permet de retirer un Pokemon de la main.
     * @param pokemon : nom du Pokemon qu'on retire
     */
    public void retirerPokemon(String pokemon) {
		for (int i = 0; i < this.m_pokemons.size(); i++) {
			if (this.m_pokemons.get(i).getNom().equals(pokemon)) {
				this.m_pokemons.remove(i);
				break;
			}
		}
    }

	public ArrayList<Pokemon> getArray() { return this.m_pokemons; }
}
