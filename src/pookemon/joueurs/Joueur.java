package pookemon.joueurs;

import pookemon.plateau.*;
import pookemon.pokemon.Pokemon;

/**
 * Classe abstraite dont les méthodes placer() et jouer() sont implémentées
 * dans les classes représentant deux types de joueurs, Utilisateur et Ordinateur.
 */
public abstract class Joueur {
    protected Pioche m_pioche;
    protected Hand m_hand;	// nous avons opté pour le mot anglais pour éviter la confusion avec main comme point d'entrée dans un programme
    protected Terrain m_terrain;
    protected Defausse m_defausse;
    protected Joueur m_adversaire;

    /**
	 * Getter, permet de récupérer la pioche du joueur.
	 * @return : une Pioche
	 */
    public Pioche getPioche() { return this.m_pioche; }

    /**
     * Getter, permet de récupérer le terrain du joueur.
     * @return : un Terrain ; pour avoir un tableau de Pokemons directement exploitable, utiliser le getter de la classe Terrain
     */
    public Terrain getTerrain() { return this.m_terrain; }

    /**
     * Getter, permet de récupérer la défausse du joueur.
     * @return : une Défausse
     */
	public Defausse getDefausse() { return this.m_defausse; }

	/**
	 * Getter, permet de récupérer la main du joueur.
	 * @return : une Hand
	 */
    public Hand getHand() { return this.m_hand; }

    /**
     * Getter, permet de récupérer l'adversaire du joueur.
	 * @return : un Joueur (humain ou ordi)
	 */
	public Joueur getAdversaire() { return this.m_adversaire; }

    /**
     * Pioche des Pokemons dans sa pioche jusqu'à en avoir cinq dans la main.
     * Remplissage avec les cartes en haut de la pioche (i.e. les "first out")
	 * La pioche étant déjà constituée, le choix n'est pas aléatoire, mais il reste caché à l'utilisateur,
	 * qu'il soit machine ou humain.
	 * Lève une exception si le jeu freeze ou est interrompu.
     */
    public void piocher() throws InterruptedException {
		while (this.m_hand.getArray().size() < 5) {
			if (!this.m_pioche.getStack().isEmpty()) {
				Pokemon cartePiochee = this.m_pioche.getStack().pop();		// retirer le Pokemon pioché de la pioche
				this.m_hand.getArray().add(cartePiochee);			// ajouter le Pokemon pioché à la main
				System.out.println("Piochage...");
			}
		}
		Thread.sleep(2000);
	}

    /**
     * Désigne l'adversaire du joueur (humain ou ordinateur).
     * @param other : joueur dont on veut récupérer l'adversaire
     */
    public void setAdversaire(Joueur other) {
		this.m_adversaire = other;
		other.m_adversaire = this;
	}

    /**
     * Méthode abstraite, modélisation générique du choix des cartes qui seront posée sur le terrain.
     */
	public abstract void remplirTerrain() throws InterruptedException;

	/**
	 * Méthode abstraite, modélisation générique de l'attaque.
	 */
    public abstract void jouer();
}
