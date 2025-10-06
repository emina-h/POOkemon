package pookemon.pokemon.pouvoirs;

import pookemon.pokemon.*;

/**
 * Classe abstraite centralisant la gestion des Pouvoirs.
 */
public abstract class Pouvoir {
	protected String m_nom;
	protected Utilisation m_util;
	protected String m_desc;

    /**
     * Getter, permet de récupérer le nom du pouvoir.
     * @return : nom du pouvoir sous forme de chaîne de caractères
     */
    public String getNomPouvoir() { return this.m_nom; }

	/**
	 * Produit la version imprimable d'un pouvoir.
	 * @return : informations sur le pouvoir, sous forme de chaîne de caractères
	 */
	@Override
	public String toString () {
		StringBuilder pouvoir = new StringBuilder();
		pouvoir.append("(");
		pouvoir.append(this.m_nom);
		if (this.m_util.equals(Utilisation.ONCE)) {
			pouvoir.append(", pouvoir unique.");
		} else {
			pouvoir.append(", pouvoir à usage multiple.");
		}
		pouvoir.append(this.m_desc);
		pouvoir.append(")");
		return pouvoir.toString();
	}
	/**
	 * Méthode abstraite, générique pour l'effet produit par le pouvoir.
	 * @param pokemonCible : pokemon affecté
	 */
	public abstract void activerEffet(Pokemon pokemonCible) ;
}
