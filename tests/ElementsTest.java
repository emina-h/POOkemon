
import org.junit.jupiter.api.Test;
import pookemon.pokemon.elements.*;

import static org.junit.jupiter.api.Assertions.*;

public class ElementsTest {
    @Test
    public void testElementsCreation() {
        Element eau = new Eau();
        Element terre = new Terre();
        Element air = new Air();
        Element feu = new Feu();

        assertNotNull(eau);
        assertNotNull(terre);
        assertNotNull(air);
        assertNotNull(feu);
    }

    @Test
    public void testElementsAvantage() {
        Element eau = new Eau();
        Element terre = new Terre();
        Element air = new Air();
        Element feu = new Feu();
        eau.setAvantageSur(feu);
        terre.setAvantageSur(eau);
        air.setAvantageSur(terre);
        feu.setAvantageSur(air);

        assertEquals(Feu.class, eau.getAvantageSur().getClass());
        assertEquals(Eau.class, terre.getAvantageSur().getClass());
        assertEquals(Terre.class, air.getAvantageSur().getClass());
        assertEquals(Air.class, feu.getAvantageSur().getClass());
    }

    @Test
    public void testElementsToString() {
        Element eau = new Eau();
        Element terre = new Terre();
        Element air = new Air();
        Element feu = new Feu();

        assertEquals("Eau", eau.toString());
        assertEquals("Terre", terre.toString());
        assertEquals("Air", air.toString());
        assertEquals("Feu", feu.toString());
    }
}
