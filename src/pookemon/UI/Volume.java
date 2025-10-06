package pookemon.UI;

import java.lang.Math;

/**
 * Classe facilitant la manipulation des volumes sonores.
 */
public class Volume {
    private float m_volume;

    /**
     * Constructeur, crée un volume initial.
     * Il est initialisé au maximum, soit à 1.
     */
    public Volume() { this.m_volume = (float) (20 * Math.log10(1.0f)); }

    /**
     * Getter, permet de récupérer le niveau de volume.
     * @return : valeur décimale entre 0 et 1
     */
    public float getVolume() { return (float) Math.pow(10, this.m_volume / 20f); }

    /**
     * Setter, permet de modifier le volume.
     * Néanmoins, sa valeur doit être comprise entre 0.0 (muet) et 1.0 (volume max).
     * @param volumeModifie : volume auquel on réinitialise
     */
    public void setVolume(float volumeModifie) {
        if (volumeModifie >= 0.0f && volumeModifie <= 1.0f) {
            this.m_volume = (float) (20 * Math.log10(volumeModifie));
            //System.out.println("Volume à : " + volumeModifie);
        } else {
            throw new IllegalArgumentException("Le volume doit être compris entre 0.0 et 1.0");
        }
    }
}
