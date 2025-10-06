package pookemon.pokemon.elements;

/** Modélise l'élément Terre, qui, par défaut, a l'avantage sur Eau - mais ce sera à spécifier
 * (voir setter setAvantageSur(Element other) de Element)
 */
public class Terre extends Element {
    /**
     * Constructeur, permet de créer une instance de Feu, élément d'affinité pour
     * certains Pokemons.
     */
	public Terre() {}

    /**
     * Renvoie le nom de l'élément imprimable.
     * @return : nom de l'élément en minuscules
     */
    @Override
    public String toString() { return "Terre"; }
}
