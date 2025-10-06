import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;

import pookemon.plateau.*;
import pookemon.pokemon.Pokemon;
import pookemon.pokemon.elements.Air;
import pookemon.pokemon.elements.Eau;
import pookemon.pokemon.elements.Feu;
import pookemon.pokemon.elements.Terre;
import pookemon.pokemon.pouvoirs.*;
import pookemon.joueurs.*;

public class OrdinateurTests {
    @Test
    public void testPiocherCarte() throws InterruptedException, FileNotFoundException {
        Joueur joueur = new Ordinateur();
        Pioche pioche = joueur.getPioche();
        int tailleAvantPioche = pioche.getStack().size();

        // Piocher une carte
        joueur.piocher();

        // Vérifier si la taille de la pioche a diminué de 5.
        assertEquals(tailleAvantPioche - 5, pioche.getStack().size());
    }

    @Test
    public void testActivationPouvoirSoinTotal() throws FileNotFoundException {

        // Créer un pouvoir de SoinTotal
        Pouvoir pouvoir = new SoinTotal();

        // Créer un Pokémon avec des points de vie de départ
        Pokemon pokemon1 = new Pokemon(2, new Feu(), new Eau(), new Terre(), new Air());

        pokemon1.setPv(40);
        int pointsVieAvantSoin = pokemon1.getPv(); // le PvInitial est minimum 100 donc on peut tester avec une valeur inférieure

        // Affecter le Pokémon et le pouvoir au joueur
        pokemon1.setPouvoir(pouvoir);

        // Activer le pouvoir de SoinTotal sur le joueur et le Pokémon
        pokemon1.getPouvoir().activerEffet(pokemon1);

        // Vérifier si les points de vie ont été correctement modifiés
        int pointsVieApresSoin = pokemon1.getPv();
        assertTrue(pointsVieApresSoin > pointsVieAvantSoin); // Les points de vie doivent augmenter après le pouvoir de SoinTotal
    }

    @Test
    public void testActivationBerserk() throws FileNotFoundException {
        // Créer un pouvoir
        Pouvoir pouvoir = new Berserk();

        Pokemon pokemon1 = new Pokemon(2, new Feu(), new Eau(), new Terre(), new Air());

        int vaAvantPouvoir = pokemon1.getValAttaque();

        // Affecter le Pokémon et le pouvoir au joueur
        pokemon1.setPouvoir(pouvoir);

        // Activer le pouvoir de Berserk sur le joueur et le Pokémon
        pokemon1.getPouvoir().activerEffet(pokemon1);

        // Vérifier
        int vaApresPouvoir = pokemon1.getValAttaque();
        assertEquals(vaApresPouvoir, vaAvantPouvoir*2);
    }

    @Test
    public void testActivationFerveurGuerriere() throws FileNotFoundException {
        // Créer un pouvoir
        Pouvoir pouvoir = new FerveurGuerriere();

        Pokemon pokemon1 = new Pokemon(2, new Feu(), new Eau(), new Terre(), new Air());

        int vaAvantPouvoir = pokemon1.getValAttaque();

        // Affecter le Pokémon et le pouvoir au joueur
        pokemon1.setPouvoir(pouvoir);

        // Activer le pouvoir sur le joueur et le Pokémon
        pokemon1.getPouvoir().activerEffet(pokemon1);

        // Vérifier
        int vaApresPouvoir = pokemon1.getValAttaque();
        assertEquals(vaApresPouvoir, vaAvantPouvoir +10);
    }

    @Test
    public void testActivationPeur() throws FileNotFoundException {
        // Créer un pouvoir
        Pouvoir pouvoir = new Peur();

        Pokemon pokemon1 = new Pokemon(2, new Feu(), new Eau(), new Terre(), new Air());

        int vaAvantPouvoir = pokemon1.getValAttaque();

        // Affecter le Pokémon et le pouvoir au joueur
        pokemon1.setPouvoir(pouvoir);

        // Activer le pouvoir sur le joueur et le Pokémon
        pokemon1.getPouvoir().activerEffet(pokemon1);

        // Vérifier
        int vaApresPouvoir = pokemon1.getValAttaque();
        assertEquals(vaApresPouvoir, vaAvantPouvoir -10);
    }

    @Test
    public void testActivationResistance() throws FileNotFoundException {
        // ¯\_(ツ)_/¯
    }

    @Test
    public void testActivationSoinDeZone() throws FileNotFoundException {

        Joueur joueur = new Ordinateur();

        // Créer un pouvoir
        Pouvoir pouvoir = new SoinDeZone();

        // Créer un Pokémon avec des points de vie de départ
        Pokemon pokemon1 = new Pokemon(2, new Feu(), new Eau(), new Terre(), new Air());
        pokemon1.setPv(40);
        Pokemon pokemon2 = pokemon1;
        Pokemon pokemon3 = pokemon1;

        int pointsVieAvantSoin = pokemon1.getPv(); // le PvInitial minimum est 100 donc on peut tester avec une valeur inférieure

        // Affecter le Pokémon et le pouvoir au joueur
        pokemon1.setPouvoir(pouvoir);

        // Activer le pouvoir de SoinTotal sur le joueur et le Pokémon
        pokemon1.getPouvoir().activerEffet(pokemon1);

        // Vérifier si les points de vie ont été correctement modifiés
        int pointsVieApresSoin = pokemon1.getPv();
        assertTrue(pointsVieApresSoin > pointsVieAvantSoin);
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
