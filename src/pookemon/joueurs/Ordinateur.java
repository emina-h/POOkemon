package pookemon.joueurs;

import java.io.FileNotFoundException;
import java.util.Random;

import pookemon.plateau.*;
import pookemon.pokemon.Pokemon;
import pookemon.pokemon.pouvoirs.*;

/**
 * Implémente le joueur automatique / ordinateur.
 */
public class Ordinateur extends Joueur {
	/**
	 * Constructeur, crée un joueur machine avec les attributs hérités de Joueur.
	 */
	public Ordinateur() throws FileNotFoundException {
		this.m_pioche = new Pioche();
		this.m_terrain = new Terrain();
		this.m_defausse = new Defausse();
		this.m_adversaire = null;

		// opération un peu spéciale : création de la main
		// Le constructeur de la classe Hand est un constructeur vide.
		this.m_hand = new Hand();
    }

	/**
	 * Retourne un rappel sur le joueur.
	 * @return : ordinateur
	 */
    @Override
    public String toString() { return "Ordinateur"; }

    /**
	 * Place une ou plusieurs cartes sur le terrain (choix automatisé).
	 * Lève une exception si le jeu freeze ou est interrompu.
     */
	@Override
    public void remplirTerrain() throws InterruptedException {

		for (int i = 0; i<3 && this.m_terrain.getOccupant(i) == null; i++) {	// on vérifie les trois cases du terrain, en remplissant celles qui sont vides
			Pokemon pokemonAPlacer = this.m_hand.getPokemon(i);
			this.m_terrain.setOccupant(i, pokemonAPlacer);				// placer le premier Pokemon de la main sur le terrain
			this.m_hand.retirerPokemon(i);								// retirer ce Pokemon de la main
			System.out.println("L'ordinateur place un Pokémon...");
		}
		Thread.sleep(2000);
    }

    /**
     * Utilise les pouvoirs de ses Pokemons.
     * Comme c'est la machine, le choix des pouvoirs se fait aléatoirement.
     * Pour chaque Pokemon du terrain, on tire au sort pour décider si son pouvoir
     * est activé ou pas.
     * Seul l'effet de leur utilisation sera affiché.
     */
	private void exercerPouvoir() {
		for (int i = 0; i < 3; i++) {
			Pokemon pokemonChoisi = this.getTerrain().getOccupant(i);
			boolean pouvoirOnOff;
			Random random = new Random();
			pouvoirOnOff = random.nextBoolean();
			if(pouvoirOnOff && pokemonChoisi!=null) {
				Pouvoir pouvoirChoisi = pokemonChoisi.getPouvoir();
				if (pouvoirChoisi instanceof Peur) { // Peur est le seul pouvoir qui affecte un Pokémon adverse.
					if (this.m_adversaire.getTerrain().getOccupant(0)!=null)
					{
						Pokemon cible = this.m_adversaire.getTerrain().getOccupant(0);
						pouvoirChoisi.activerEffet(cible);
					}
					else if (this.m_adversaire.getTerrain().getOccupant(1)!=null)
					{
						Pokemon cible = this.m_adversaire.getTerrain().getOccupant(1);
						pouvoirChoisi.activerEffet(cible);
					}
					else if (this.m_adversaire.getTerrain().getOccupant(2)!=null)
					{
						Pokemon cible = this.m_adversaire.getTerrain().getOccupant(2);
						pouvoirChoisi.activerEffet(cible);
					}
				}
				else
					pouvoirChoisi.activerEffet(pokemonChoisi);
					// par défault, les pouvoirs sur les alliés sont auto-exercés.
				System.out.println("L'ordinateur active le pouvoir de "+pokemonChoisi.getNom()+" !\n");
			}
		}
	}

	/**
     * Attaque les Pokemons du joueur, dans l'ordre de son terrain.
     */
	@Override
    public void jouer() {
		this.exercerPouvoir();
		for (int i = 0; i < 3; i++) {
			Pokemon pokemonAttaquant = this.m_terrain.getOccupant(i);
			if (pokemonAttaquant != null && this.m_adversaire != null) {
			// !!! Pour l'instant, aucune stratégie d'attaque n'est adopté : le Pokemon attaque le Pokemon adverse ayant le même indice.
				try {
					Pokemon pokemonAdverse = this.m_adversaire.getTerrain().getOccupant(i);
					if (pokemonAdverse != null && pokemonAdverse.getPv()>0) {
						pokemonAttaquant.attaquer(pokemonAdverse);
					}
				} catch (NullPointerException e) {
					// si un Pokemon adverse est null
					System.out.println("L'adversaire n'a pas tous ses Pokemons.");
				}
            }
		}
    }
}
