import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import pookemon.joueurs.Joueur;
import pookemon.joueurs.Ordinateur;
import pookemon.joueurs.Utilisateur;
import pookemon.pokemon.Pokemon;
import pookemon.pokemon.elements.*;

import java.io.FileNotFoundException;

public class PokemonTest {
    @Test
    public void testPokemonCreation() {
        try {
            Eau eau = new Eau();
            Terre terre = new Terre();
            Air air = new Air();
            Feu feu = new Feu();

            Pokemon pokemon = new Pokemon(1, feu, eau, terre, air);

            assertNotNull(pokemon);
            assertTrue(100<=pokemon.getPv());
            assertTrue(pokemon.getPv()<=200);
            assertEquals(pokemon.getPv(), pokemon.getPvInitial());
            assertEquals(10, pokemon.getValAttaque());
            assertNotNull(pokemon.getElement());
            assertNull(pokemon.getPouvoir());
            assertNull(pokemon.getMaitre()); // Assumption: m_maitre and m_pouvoir are not set in the constructor

        } catch (FileNotFoundException e) {
            fail("File not found exception");
        }
    }

    @Test
    public void testPokemonAttack() {
        try {
            Eau eau = new Eau();
            Terre terre = new Terre();
            Air air = new Air();
            Feu feu = new Feu();

            Pokemon attacker = new Pokemon(1, feu, eau, terre, air);
            Pokemon other = new Pokemon(2, feu, eau, terre, air);

            Joueur j1 = new Ordinateur();
            Joueur j2 = new Utilisateur("Ali");
            j1.setAdversaire(j2);
            j2.setAdversaire(j1);

            attacker.setMaitre(j1);
            other.setMaitre(j2);

            j1.getTerrain().setOccupant(0,attacker);
            j2.getTerrain().setOccupant(0, other);

            int otherInitialPV = other.getPv();
            attacker.attaquer(other);

            int expectedPV = otherInitialPV - attacker.getValAttaque();

            assertEquals(expectedPV, other.getPv());

        } catch (FileNotFoundException e) {
            fail("File not found exception");
        }
    }
}
