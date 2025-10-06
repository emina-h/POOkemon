package pookemon.partie;

import pookemon.UI.Affichage;
import pookemon.joueurs.*;

/** Modélise le tour d'un seul joueur, ordinateur ou humain.
 */
public class Tour {
	private final int m_numTour;
	private final Joueur m_joueurTour;

	/**
	 * Constructeur, permet de créer un tour à partir d'un numéro et d'un Joueur.
	 * Les tours de rôle sont gérés dans 'partie'.
	 * @param num : numéro du tour, normalement géré au niveau de la partie
	 * @param joueur : l'un des deux joueurs existants
	 */
	public Tour(int num, Joueur joueur) {
		this.m_numTour = num;
		this.m_joueurTour = joueur;
	}

	/**
	 * Regroupe les actions du joueur qui constitue son tour.
	 * Lève une exception si le jeu freeze ou est interrompu.
	 */
	public void faireTour() throws InterruptedException {
		System.out.println("\033[2J\033[H");
		System.out.println("===== Tour "+this.m_numTour+" : "+this.m_joueurTour+" =====\n");

		this.m_joueurTour.piocher();

		if (this.m_joueurTour instanceof Utilisateur) {
			Affichage.TerrainTotal(this.m_joueurTour.getAdversaire().getTerrain(), this.m_joueurTour.getTerrain());
			Affichage.afficherMain(this.m_joueurTour.getHand());
			this.m_joueurTour.remplirTerrain();
			this.m_joueurTour.jouer();
			Affichage.TerrainTotal(this.m_joueurTour.getAdversaire().getTerrain(), this.m_joueurTour.getTerrain());
		}
		else {
			this.m_joueurTour.remplirTerrain();
			this.m_joueurTour.jouer();
			Thread.sleep(3000);
		}

	}

	/**
	 * Permet d'obtenir des informations imprimables sur un tour (numéro et joueur)
	 * @return : infos sur le tour
	 */
	@Override
	public String toString() { return "Tour n° " + this.m_numTour + " : " + this.m_joueurTour.toString() + " a joué."; }
}
