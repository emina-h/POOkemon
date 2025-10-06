package pookemon.pokemon;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

import pookemon.pokemon.elements.*;
import pookemon.pokemon.pouvoirs.*;
import pookemon.joueurs.Joueur;

/**
 * Classe centrale, qui implémente une carte Pokemon avec toutes ses caractéristiques.
 * Appartient à quelqu'un.
 */
public class Pokemon {
    private final String m_nom;
    private final int m_pvInitial;
    private int m_pv;
    private int m_valAttaque;
    private Element m_element;
    private Pouvoir m_pouvoir;
    private Joueur m_maitre;

    /**
     * Constructeur, permet de créer un Pokemon aléatoirement, depuis un indice dans la base de Pokemon stockée dans le
     * fichier src/data/pokemons.csv.
     * @param numero
     * @param feu
     * @param eau
     * @param terre
     * @param air
     */
    public Pokemon(int numero, Feu feu, Eau eau, Terre terre, Air air) throws FileNotFoundException {
        this.m_pouvoir = null;
		ArrayList<ArrayList<String>> pokedex = obtenirPokedex();

		this.m_nom = pokedex.get(numero).get(1); //le nom du pokémon
		switch (pokedex.get(numero).get(2)) { //le type du pokémon
			case "Feu":
				this.m_element = feu;
                this.m_element.setAvantageSur(air);
				break;
			case "Eau":
				this.m_element = eau;
                this.m_element.setAvantageSur(feu);
				break;
			case "Roche":
			case "Sol":
				this.m_element = terre;
                this.m_element.setAvantageSur(eau);
				break;
			case "Vol":
				this.m_element = air;
                this.m_element.setAvantageSur(terre);
				break;
			default:
				break;
		}

		Random randVa = new Random();
		int va;
		do {
			va = randVa.nextInt(10, 41);
		} while (va % 10 != 0);
		this.m_valAttaque = va;

		Random randPv = new Random();
		int pv;
		do {
			pv = randPv.nextInt(100, 201);
		} while (pv % 10 != 0);
		this.m_pv = 40;
		this.m_pvInitial = 40;
	}

    /**
     * Scanne un fichier .csv pour retourner une liste des pokémons de type feu, eau, roche, sol, et vol.
     * @return la liste des pokémons contenant les détails de leurs attributs
     * @throws FileNotFoundException dans le cas où le Scanner ne trouve pas la source
     */
    public static ArrayList<ArrayList<String>> obtenirPokedex() throws FileNotFoundException {

        Scanner sc;
        try {
            sc = new Scanner(new File("src/data/pokemons.csv"));
        }
        catch (FileNotFoundException e) {
            sc = new Scanner(new File("data/pokemons.csv"));
        }
        ArrayList<ArrayList<String>> pokedex = new ArrayList<>(); //une liste, dont chaque valeur correspond à un
        // pokémon, avec ses attributs dans une sous-liste. Le nom est à l'indice 1, le type à l'indice 2.

        while (sc.hasNextLine())
        {
            ArrayList<String> attributs = getRecordFromLine(sc.nextLine());
            if (attributs.get(2).equals("Feu") || attributs.get(2).equals("Eau") || attributs.get(2).equals("Sol") ||
                    attributs.get(2).equals("Roche") || attributs.get(2).equals("Vol"))
            {
                if (!attributs.get(1).contains(" d ") && !attributs.get(1).contains(" de ")) pokedex.add(attributs);
            }
        }
        return pokedex;
    }

    /**
     * Retourne une liste de "mots" en séparant une grande chaine de caractères contenant ces mots séparés par des points-virgules.
     * @param line la chaine de caractères à diviser
     * @return : la liste des "mots"
     */
    public static ArrayList<String> getRecordFromLine(String line) {
        ArrayList<String> values = new ArrayList<>();
        Scanner rowScanner = new Scanner(line);
        rowScanner.useDelimiter(";");
        while (rowScanner.hasNext())
        {
            values.add(rowScanner.next());
        }
        return values;
    }

    /**
     * Getter, permet de récupérer le nom du Pokemon.
     * @return : nom du Pokemon (normalement tiré de la base de données)
     */
    public String getNom() { return this.m_nom; }

    /**
     * Getter, permet de récupérer les points de vie du Pokemon.
     * @return : points de vie (nombre entier)
     */
    public int getPv() { return this.m_pv; }
    public int getPvInitial() {return this.m_pvInitial;}

    /**
     * Getter, permet de récupérer les points de vie initiaux du Pokemon.
     * @return : points de vie (nombre entier)
     */
    public int getPvI() { return this.m_pvInitial; }


    /**
     * Getter, permet de récupérer la force d'attaque du Pokemon.
     * @return : force d'attaque du Pokemon (nombre entier)
     */
    public int getValAttaque() { return this.m_valAttaque; }

    /**
     * Settr, permet de modifier la force d'attaque du Pokemon.
     * @param nvValAttaque : force d'attaque du Pokemon (nombre entier)
     */
    public void setValAttaque(int nvValAttaque) { this.m_valAttaque = nvValAttaque; }

    /**
     * Getter, permet de récupérer l'affinité du Pokemon.
     * @return : élément associé au Pokemon
     */
	public Element getElement() { return this.m_element; }

	/**
     * Getter, permet de récupérer le pouvoir du Pokemon.
     * @return : un pouvoir
     */
	public Pouvoir getPouvoir() { return this.m_pouvoir; }

    public void setPouvoir(Pouvoir pouvoir) {this.m_pouvoir = pouvoir;}
    /**
     * Setter, permet de réinitialiser les points de vie du Pokemon.
     * @param nvPV : nouveaux points de vie
     */
    public void setPv(int nvPV) { this.m_pv = nvPV; }

    /**
     * Permet de connaître le maître du Pokemon.
     * @return : joueur (humain ou machine) qui a élevé ce Pokemon
     */
    public Joueur getMaitre() { return this.m_maitre; }

    /**
     * Setter, permet d'initialiser le maitre du Pokémon.
     * @param maitre : nouveau maitre
     */
    public void setMaitre(Joueur maitre) {this.m_maitre = maitre;}

    /**
     * Retourne un bloc de texte présentant le pokémon, avec nom, élément, PV, VA.
     * @return description du Pokémon
     */
    @Override
    public String toString()
    {
        return "nom : " + m_nom +", type : " + m_element.toString()+", points de vie : " + m_pv+", force d'attaque : "
                + m_valAttaque+" "+ m_pouvoir;
    }

    /**
     * Permet de comparer.
     * @return : true si les deux éléments sont identiques, false sinon
     */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    /**
     * Diminue les PVs d'un pokémon de la force d'attaque du pokémon qui appelle la procédure.
     * @param other pokémon à attaquer
     */
    public void attaquer(Pokemon other) {

        int attaque = this.m_valAttaque;
        if (this.m_element.getAvantageSur()==other.getElement()) {
			attaque +=10;		// un avantage d'affinité augmente une attaque de 10
        }
        else if (other.getElement().getAvantageSur()==this.m_element) {
			attaque -=10;		// un désavantage d'affinité diminue une attaque de 10
        }

        other.setPv(other.getPv()-attaque);
        System.out.println(this.m_nom+" attaque "+other.m_nom+" !");
        // si le Pokemon attaqué perd ses points de vie, il va dans la défausse de l'adversaire
        if (other.getPv()<=0) {
            for (int i = 0; i<3; i++)
            {
                if (this.m_maitre.getAdversaire().getTerrain().getOccupant(i).getNom().equals(other.m_nom))
                {
                    this.m_maitre.getAdversaire().getTerrain().setOccupant(i, null);
                    this.m_maitre.getAdversaire().getDefausse().setDefausse(other);
                    System.out.println("\033[38;5;11m"+other.getNom()+" est vaincu et quitte le terrain.\n\033[0m");
                    break;
                }
            }
        }
    }
}
