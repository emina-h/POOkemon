package pookemon.pokemon.elements;

/** Implémente l'élément Eau, qui, par défaut, a l'avantage sur Feu - mais ce sera à spécifier
 * (voir setter setAvantageSur(Element other) de Element)
 */
public class Eau extends Element {
    /**
     * Constructeur, permet de créer une instance de Eau, élément d'affinité pour
     * certains Pokemons.
     */
	public Eau() {}

    /**
     * Getter, renvoie l'élément sur lequel Eau a l'avantage.
     * @return : Feu par défaut, sinon un autre élément si modifié.
     */
    @Override
    public Element getAvantageSur() { return this.m_avantageSur; }

    /**
     * Setter, initialise l'élément sur lequel Eau à l'avantage.
     * @param element : élément qui remplacera celui par défaut.
     */
    @Override
    public void setAvantageSur(Element element) { this. m_avantageSur = element; }

    /**
     * Renvoie le nom de l'élément imprimable.
     * @return : nom de l'élément en minuscules
     */
    @Override
    public String toString() { return "Eau"; }

}

