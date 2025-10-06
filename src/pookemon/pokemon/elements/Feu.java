package pookemon.pokemon.elements;

/** Modélise l'élément Feu, qui, par défaut, a l'avantage sur Air - mais ce sera à spécifier
 * (voir setter setAvantageSur(Element other) de Element)
 */
public class Feu extends Element {
    /**
     * Constructeur, permet de créer une instance de Feu, élément d'affinité pour
     * certains Pokemons.
     */
	public Feu() {}

    /**
     * Renvoie le nom de l'élément imprimable.
     * @return : nom de l'élément en minuscules
     */
    @Override
    public String toString() { return "Feu"; }
}


