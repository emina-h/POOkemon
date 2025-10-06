package pookemon.partie;

import pookemon.joueurs.*;
import pookemon.UI.*;
import pookemon.pokemon.Pokemon;
import pookemon.pokemon.pouvoirs.*;

import java.io.FileNotFoundException;
import java.util.*;

/** Modélise une partie de « POOkemon ».
 */
public class Partie {
	private final ArrayList<Joueur> m_joueurs;
	private final ArrayList<Tour> m_tours;

	/**
	 * Constructeur, permet de créer une partie vierge.
	 * Les joueurs, en revanche, seront instanciés ici même,
	 * ainsi que leurs pioches respectives.
	 * Le premier à jouer est choisi aléatoirement, sa pioche est mise à
	 * 20 cartes (21 par défaut).
	 * Lève une exception si le jeu freeze ou est interrompu.
	 */
	public Partie() throws InterruptedException, FileNotFoundException {

		System.out.println("\033[2J\033[H");

		// initialisation des attributs
		this.m_joueurs = new ArrayList<>();
		this.m_tours = new ArrayList<>();

		// saisie du nom du joueur
		System.out.println("Comment vous appelez-vous ?");
		Affichage.LigneDeCommande();
		Scanner sc = new Scanner(System.in);
		String nomJoueurHumain = sc.nextLine();

		// enregistrement des joueurs
		Joueur ordi = new Ordinateur();
		Joueur humain = new Utilisateur(nomJoueurHumain);
		humain.setAdversaire(ordi);
		ordi.setAdversaire(humain);

		// déterminer qui commence
		Random rand = new Random();
		Affichage.Demarrage();
		if (rand.nextBoolean()) {
			System.out.println("--> C'est vous qui commencez !\n");
			Thread.sleep(2000);
			humain.getPioche().getStack().pop(); // la pioche du premier joueur passe à 20.
			this.m_joueurs.add(humain);
			this.m_joueurs.add(ordi);
		} else {
			System.out.println("--> C'est l'ordinateur qui commence !\n");
			Thread.sleep(2000);
			ordi.getPioche().getStack().pop(); // la pioche du premier joueur passe à 20.
			this.m_joueurs.add(ordi);
			this.m_joueurs.add(humain);
		}

		// attribution des pouvoirs

		ArrayList<Pouvoir> pouvoirs = initialiserPouvoirs();
		List<Pokemon> pokemonsList = new ArrayList<>();
        pokemonsList.addAll(this.m_joueurs.get(0).getPioche().getStack());
        pokemonsList.addAll(this.m_joueurs.get(1).getPioche().getStack());
		distribuerPouvoirs(pouvoirs, pokemonsList);
		reinitialiserPiles(pokemonsList);

		this.m_joueurs.get(0).piocher();
		this.m_joueurs.get(1).piocher();
	}

	/**
	 * Getter, permet de récupérer les deux adversaires.
	 * @return : un tableau de deux cases stockant les deux joueurs
	 */
	public ArrayList<Joueur> getJoueurs() { return this.m_joueurs; }

	public ArrayList<Tour> getTours() { return this.m_tours; }

	/**
	 * Détermine le gagnant.
	 * @return : le Joueur gagnant (une instance de classe)
	 */
	public Joueur getGagnant() {
		// récupérer les deux joueurs
		Joueur j1 = this.m_joueurs.get(0);
		Joueur j2 = this.m_joueurs.get(1);

		// vérifier si la pioche de l'un des joueurs est vide
		if (j1.getPioche().getStack().isEmpty()) {
			return j1.getAdversaire();
		}  if (j2.getPioche().getStack().isEmpty()) {
			return j2.getAdversaire();
		}
		   return null;
	}

	public ArrayList<Pouvoir> initialiserPouvoirs() {
		ArrayList<Pouvoir> pouvoirs = new ArrayList<>();
		pouvoirs.add(new Berserk());
		pouvoirs.add(new FerveurGuerriere());
		pouvoirs.add(new Peur());
		pouvoirs.add(new Resistance());
		pouvoirs.add(new SoinDeZone());
		pouvoirs.add(new SoinPermanent());
		pouvoirs.add(new SoinSimple());
		pouvoirs.add(new SoinTotal());
		return pouvoirs;
	}

	public void distribuerPouvoirs(ArrayList<Pouvoir> pouvoirs, List<Pokemon> pokemonsList) {

		for (int i = 0; i < pouvoirs.size(); i++) {
			pokemonsList.get(i).setPouvoir(pouvoirs.get(i));
		}
		for (int i = pouvoirs.size(); i < pokemonsList.size(); i++) {
			pokemonsList.get(i).setPouvoir(new Default());
		}
		Collections.shuffle(pokemonsList);
	}

	public void reinitialiserPiles(List<Pokemon> pokemonsList) {
		// Réinitialiser les piles des deux joueurs

		m_joueurs.get(0).getPioche().getStack().clear();
		m_joueurs.get(1).getPioche().getStack().clear();

		// Répartir les Pokémon entre les deux piles
		for (int i = 0; i < pokemonsList.size(); i++) {
			if (i % 2 == 0)
				m_joueurs.get(1).getPioche().getStack().push(pokemonsList.get(i));
			else
				m_joueurs.get(0).getPioche().getStack().push(pokemonsList.get(i));
		}
		for (Pokemon pokemon : m_joueurs.get(0).getPioche().getStack())
			pokemon.setMaitre(m_joueurs.get(0));
		for (Pokemon pokemon : m_joueurs.get(1).getPioche().getStack())
			pokemon.setMaitre(m_joueurs.get(1));
	}

	/**
	 * Présente, sous une forme imprimable, des informations sur la partie.
	 * @return : infos sur la partie sous forme de chaîne de caractères
	 */
	@Override
	public String toString(){
		return "Partie de " + this.m_tours.size() + " tours, " + this.getGagnant().toString() + " a gagné.";
	}
}
