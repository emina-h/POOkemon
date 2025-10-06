package pookemon.plateau;

import pookemon.pokemon.Pokemon;
import java.util.ArrayList;

/** Implémente le terrain de trois cases appartenant à un joueur.
 */
public class Terrain {
	private final ArrayList<Pokemon> m_pokemons;

	/**
	 * Constructeur, permet de créer le terrain d'un joueur (ordinateur ou humain).
	 * Au départ, il est vide.
	 */
	public Terrain() {
		this.m_pokemons = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			this.m_pokemons.add(null);
		}
	}

	/**
     * Getter, permet de récupérer le terrain du joueur.
     * @return : tableau de trois cases, les cases non vides étant occupées par des Pokemons.
     */
    public ArrayList<Pokemon> getArray() { return this.m_pokemons; }

	/**
	 * Getter, récupère une carte Pokemon posée sur le terrain.
	 * @param index : indice de l'emplacement, de 0 à 2
	 * @return : Pokemon posé à l'emplacement passé en paramètre
	 */
	public Pokemon getOccupant(int index) {
		if (index < 0 || index > 2) {
            throw new IllegalArgumentException("Erreur : le terrain n'a que trois emplacements.\n");
        }
        return this.m_pokemons.get(index);
	}

	/**
	 * Setter, permet de poser la carte sur un emplacement vide du terrain.
	 * @param index : indice de l'emplacement, de 0 à 2
	 * @param pokemon : nouvelle carte Pokemon qui sera placée
	 */
	public void setOccupant(int index, Pokemon pokemon) {
		if (index < 0 || index > 2) {
            throw new IllegalArgumentException("Erreur : le terrain n'a que trois emplacements.\n");
        }
        else if (this.getOccupant(index) != null) {
			if (pokemon!=null)
				throw new IllegalArgumentException("Erreur : il y a un autre Pokemon à cet emplacement.\n");
        }
        this.m_pokemons.set(index, pokemon);
	}

	/**
	 * Renvoie le nombre de places vides sur un terrain.
	 * @return : nombre de 0 à 3
	 */
	public int nbPlaceVide() {
		int vides = 0;
		for (Pokemon emplacement : this.m_pokemons) {
			if (emplacement==null) vides++;
		}
		return vides;
	}

	/**
	 * Renvoie des informations sur un emplacement spécifique d'un terrain.
	 * @param i : index de l'emplacement
	 * @return : description d'un emplacement sur le terrain, sur plusieurs lignes
	 * organisées en tableau
	 */
	public ArrayList<String> emplacementToArray(int i)
	{
        ArrayList<String> stats = new ArrayList<>();
        if (this.m_pokemons.get(i)==null)
		{
            for (int j = 0; j < 4; j++) stats.add("");
        }
		else {
            stats.add("  "+this.m_pokemons.get(i).getNom());
			stats.add(" Affinité: "+this.m_pokemons.get(i).getElement());
			stats.add(" Attaque: "+this.m_pokemons.get(i).getValAttaque());
			stats.add(" Vie: "+this.m_pokemons.get(i).getPv()+"/"+this.m_pokemons.get(i).getPvInitial());
			stats.add("("+this.m_pokemons.get(i).getPouvoir().getNomPouvoir()+")");
        }
        return stats;
    }
}
