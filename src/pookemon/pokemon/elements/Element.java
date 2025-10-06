package pookemon.pokemon.elements;

/**
 * Classe abstraite de l'élément.
 * Méthodes abstraites implémentées dans les classes concrètes (liste extensible)
 * Terre, Feu, Eau et Air. */
public abstract class Element {
	protected Element m_avantageSur = this;

	/** Getter, pour récupérer l'élément sur lequel on a l'avantage.
	 * @return : un autre élément
	 */
    public Element getAvantageSur() { return this.m_avantageSur; }

    /** Setter, utilisé initialiser l'élément sur lequel on a l'avantage.
	 * @param other : un autre élément
     */
    public void setAvantageSur(Element other) { this.m_avantageSur = other; }

    /** Affiche le nom de l'élément.
     * @return : nom de l'élément imprimable
     */
    public abstract String toString();

}
