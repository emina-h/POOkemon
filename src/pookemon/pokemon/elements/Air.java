package pookemon.pokemon.elements;

/** Implémente l'élément Air, qui, par défaut, a l'avantage sur Terre - mais ce sera à spécifier
 * (voir setter setAvantageSur(Element other) de Element)
 */
public class Air extends Element {
    /**
     * Constructeur, permet de créer une instance de Air, élément d'affinité pour
     * certains Pokemons.
     */
	public Air() {}

    /**
     * Renvoie le nom de l'élément imprimable.
     * @return : nom de l'élément en minuscules
     */
    @Override
    public String toString() { return "Air"; }
}
