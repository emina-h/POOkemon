import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import pookemon.joueurs.Joueur;
import pookemon.joueurs.Utilisateur;
import pookemon.pokemon.Pokemon;
import pookemon.pokemon.elements.Air;
import pookemon.pokemon.elements.Eau;
import pookemon.pokemon.elements.Feu;
import pookemon.pokemon.elements.Terre;
import pookemon.pokemon.pouvoirs.*;
import pookemon.plateau.*;

import java.io.FileNotFoundException;

public class UtilisateurTests {
    @Test
    public void testPiocherCarte() throws InterruptedException, FileNotFoundException {
        Joueur joueur = new Utilisateur("Aurélie");
        Pioche pioche = joueur.getPioche();
        int tailleAvantPioche = pioche.getStack().size();

        // Piocher une carte
        joueur.piocher();

        // Vérifier si la taille de la pioche a diminué de 5.
        assertEquals(tailleAvantPioche - 5, pioche.getStack().size());
    }

	@Test
    public void testActivationPouvoirSoinTotal() throws FileNotFoundException {
        Joueur joueur = new Utilisateur("Peppa Pig");

        // Créer un pouvoir de SoinTotal
        Pouvoir pouvoir = new SoinTotal();

        // Créer un Pokémon avec des points de vie de départ
        Pokemon pokemon = new Pokemon(3, new Feu(), new Eau(), new Terre(), new Air());
        pokemon.setPv(40); // valeur inférieure de test
        int pointsVieAvantSoin = pokemon.getPv();

        // Affecter le Pokémon et le pouvoir au joueur
        pokemon.setPouvoir(pouvoir);
        joueur.getTerrain().setOccupant(0, pokemon);

        // Activer le pouvoir de soin total sur le joueur et le Pokémon
        pokemon.getPouvoir().activerEffet(pokemon);

        // Vérifier si les points de vie ont été correctement modifiés
        int pointsVieApresSoin = pokemon.getPv();
        assertTrue(pointsVieApresSoin > pointsVieAvantSoin); // Les points de vie doivent augmenter après le pouvoir de SoinTotal
    }

    @Test
    public void testActivationBerserk() throws FileNotFoundException {

    }

    @Test
    public void testActivationFerveurGuerriere() throws FileNotFoundException {

    }

    @Test
    public void testActivationPeur() throws FileNotFoundException {

    }

    @Test
    public void testActivationResistance() throws FileNotFoundException {

    }

    @Test
    public void testActivationSoinDeZone() {

    }

    @Test
    public void testActivationSoinPermanent() {

    }

    @Test
    public void testActivationSoinSimple() {

    }

    @Test
    public void testActivationSoinTotal() {

    }
}
