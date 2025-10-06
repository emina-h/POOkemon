import pookemon.UI.Affichage;
import pookemon.UI.Son;
import pookemon.joueurs.Joueur;
import pookemon.joueurs.Utilisateur;
import pookemon.partie.*;

import java.io.File;
import java.io.FileNotFoundException;

import static pookemon.UI.Affichage.GameOver;
import static pookemon.UI.Affichage.afficherMain;

public class POOkemon
{
    public static void main(String[] args) throws InterruptedException, FileNotFoundException {

        Son player;

		try {player = new Son(new File("src/data/dawn.wav"));}
        catch (NullPointerException e) {
            player = new Son(new File("../../data/sounds/dawn.wav"));
        }
        player.playSound();
        player.stopSound();

        Partie partie = new Partie();
        Joueur j1 = partie.getJoueurs().get(0);
        Joueur j2 = partie.getJoueurs().get(1);

        if (j1 instanceof Utilisateur)
        {
            Affichage.TerrainTotal(j2.getTerrain() , j1.getTerrain());
            afficherMain(j1.getHand());
            ((Utilisateur) j1).remplirTerrainDebut();
            j2.remplirTerrain();
            Affichage.TerrainTotal(j2.getTerrain() , j1.getTerrain());
        }
        else
        {
            j1.remplirTerrain();
            Affichage.TerrainTotal(j1.getTerrain(), j2.getTerrain());
            afficherMain(j2.getHand());
            ((Utilisateur) j2).remplirTerrainDebut();
            Affichage.TerrainTotal(j1.getTerrain(),j2.getTerrain());
        }

        int numTour = 0;
        while (partie.getGagnant()==null)
        {
            numTour++;
            Tour tourActuel = new Tour(numTour , j1);
            partie.getTours().add(tourActuel);
            tourActuel.faireTour();
            tourActuel = new Tour(numTour, j2);
            tourActuel.faireTour();

        }
        if (partie.getGagnant() instanceof Utilisateur) System.out.println("VOUS AVEZ GAGNE !\n");
        else System.out.println("VOUS AVEZ PERDU !\n");
        GameOver();
        try {player = new Son(new File("src/data/victory.wav"));}
        catch (NullPointerException e) {
            player = new Son(new File("../../data/sounds/victory.wav"));}
        player.playSound();
        player.stopSound();
    }
}
