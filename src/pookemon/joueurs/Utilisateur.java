package pookemon.joueurs;

import pookemon.pokemon.Pokemon;
import pookemon.pokemon.pouvoirs.*;
import pookemon.plateau.*;
import pookemon.UI.Affichage;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Implémente un joueur humain.
 */
public class Utilisateur extends Joueur {
	private final String m_nom;

	/**
	 * Constructeur, crée un joueur humain avec les attributs hérités de Joueur.
	 * @param nom : nom du joueur humain (à saisir au début du jeu)
	 */
	public Utilisateur(String nom) throws FileNotFoundException {
		this.m_nom = nom;
		this.m_pioche = new Pioche();
		this.m_terrain = new Terrain();
		this.m_defausse = new Defausse();

		// opération un peu spéciale : création de la main
		// Le constructeur de la classe Hand est un constructeur vide.
		this.m_hand = new Hand();
    }

	/**
	 * Retourne un rappel sur le joueur.
	 * @return : joueur accompagné de son numéro
	 */
    @Override
    public String toString() { return this.m_nom; }

    /**
	 * Place une ou plusieurs cartes sur le terrain (au choix).
     */
    @Override
    public void remplirTerrain() {
		for (int i = 0; i < 3; i++) {
			while (this.m_terrain.getOccupant(i) == null) {
				System.out.println("Quel Pokemon voulez-vous placer, " + this + " ? ("+this.m_terrain.nbPlaceVide()+")");
				Affichage.LigneDeCommande();
				Scanner sc = new Scanner(System.in);
				String reponse = sc.nextLine();
				boolean found = false;
				for (int j = 0; j < this.m_hand.getArray().size(); j++) //compare à tous les Pokémons de la main :
				{
					if (this.m_hand.getArray().get(j).getNom().equals(reponse))
					{
						this.m_terrain.setOccupant(i, this.m_hand.getArray().get(j));
						this.m_hand.retirerPokemon(reponse);
						Affichage.TerrainTotal(this.m_adversaire.getTerrain(), this.m_terrain);
						found = true;
						break;
					}
				}
				if (!found) System.out.println("Veuillez saisir un Pokémon en respectant la casse.");
			}
		}
    }

	public void remplirTerrainDebut() {
		for (int i = 0; i < 3; i++) {
			while (this.m_terrain.getOccupant(i) == null) {
				System.out.println("Quel Pokemon voulez-vous placer, " + this + " ? ("+this.m_terrain.nbPlaceVide()+")");
				Affichage.LigneDeCommande();
				Scanner sc = new Scanner(System.in);
				String reponse = sc.nextLine();
				boolean found = false;
				for (int j = 0; j < this.m_hand.getArray().size(); j++) //compare à tous les Pokémons de la main :
				{
					if (this.m_hand.getArray().get(j).getNom().equals(reponse))
					{
						this.m_terrain.setOccupant(i, this.m_hand.getArray().get(j));
						this.m_hand.retirerPokemon(reponse);
						found = true;
						break;
					}
				}
				if (!found) System.out.println("Veuillez saisir un Pokémon en respectant la casse.");
			}
		}
	}

    /**
     * Utilise les pouvoirs de ses Pokemons.
     * L'utilisateur décide s'il veut jouer les pouvoirs de ses Pokemons et si oui, lesquels.
     * L'effet produit est affiché.
     */
	private void exercerPouvoir() {
		for (int i = 0; i < 3; i++) {
			Pokemon pokemonChoisi = this.getTerrain().getOccupant(i);
			if (!(pokemonChoisi.getPouvoir() instanceof Default))
			{
				System.out.println("Voulez-vous utiliser le pouvoir de " + pokemonChoisi.getNom() + " ? (y/n)");
				Affichage.LigneDeCommande();
				Scanner sc = new Scanner(System.in);
				String reponse = sc.nextLine();
				if(reponse.equals("y")) {
					Pouvoir pouvoirChoisi = pokemonChoisi.getPouvoir();
					boolean found = false;
					while (!found)
					{
						System.out.println("Quel Pokémon voulez-vous affecter ?");
						Affichage.LigneDeCommande();
						Scanner sc2 = new Scanner(System.in);
						reponse = sc2.nextLine();
						for (int j = 0; j < this.m_adversaire.getTerrain().getArray().size(); j++) //compare à tous les pokémons du terrain :
						{
							try {
								if (this.m_adversaire.getTerrain().getArray().get(j).getNom().equals(reponse))
								{
									// /!\ on suppose que l'utilisateur a choisi un Pokémon adverse. Condition manquante
									Pokemon cible = this.m_adversaire.getTerrain().getArray().get(j);
									found = true;
									pouvoirChoisi.activerEffet(cible);
									break;
								}
							} catch (NullPointerException ignore) {}

						}
						if (!found) System.out.println("Veuillez saisir un Pokémon en respectant la casse.");
					}
				}
			}
		}
	}

	/**
     * Attaque les Pokemons de l'ordinateur.
     */
	@Override
	public void jouer() {
		this.exercerPouvoir();

		ArrayList<Pokemon> appel = new ArrayList<>(3);
		// sert à vérifier que chaque Pokémon du terrain a été appelé une et une seule fois.
		for (int i = 0; i < 3; i++)
		{
			boolean found = false;
			Pokemon attaquant = null;
			Pokemon cible;
			while (!found)
			{
				System.out.println("Avec quel Pokémon voulez-vous attaquer ? ("+(3-i)+")");
				Affichage.LigneDeCommande();
				Scanner sc = new Scanner(System.in);
				String reponse = sc.nextLine();
				for (int j = 0; j < this.m_terrain.getArray().size(); j++) //compare à tous les pokémons du terrain :
				{
					if (this.m_terrain.getArray().get(j).getNom().equals(reponse) && !appel.contains(this.m_terrain.getArray().get(j)))
					{
						attaquant = this.m_terrain.getArray().get(j);
						appel.add(attaquant);
						found = true;
						break;
					}
				}
				if (!found) System.out.println("Veuillez saisir un Pokémon en respectant la casse.");
			}

			found = false;
			while (!found)
			{
				System.out.println("Quel Pokémon adverse voulez-vous attaquer ?");
				Affichage.LigneDeCommande();
				Scanner sc2 = new Scanner(System.in);
				String reponse = sc2.nextLine();
				for (int j = 0; j < this.m_adversaire.getTerrain().getArray().size(); j++) //compare à tous les pokémons du terrain :
				{
					try {
						if (this.m_adversaire.getTerrain().getArray().get(j).getNom().equals(reponse))
						{
							cible = this.m_adversaire.getTerrain().getArray().get(j);
							found = true;
							attaquant.attaquer(cible);
							break;
						}
					} catch (NullPointerException ignore) {}

				}
				if (!found) System.out.println("Veuillez saisir un Pokémon en respectant la casse.");
			}
		}
	}
}
