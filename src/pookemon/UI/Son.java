package pookemon.UI;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.io.File;


/**
 * Classe permettant de mettre de la musique dans notre jeu.
 */
public class Son {
    private Clip m_clip;
    private Volume m_volume;

    /**
     * Constructeur.
     * Charge un fichier audio.
     *
     * @param filepath : chemin du fichier audio
     */
    public Son(File filepath) {
        try {
            // initialiser les attributs
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(filepath);
            this.m_clip = AudioSystem.getClip();
            this.m_volume = new Volume();

            // ouvrir le fichier audio
            this.m_clip.open(audioInputStream);

            // ajuster le volume
            FloatControl control = (FloatControl) this.m_clip.getControl(FloatControl.Type.MASTER_GAIN);
            control.setValue(this.m_volume.getVolume()); // le volume doit être converti

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Setter, permet de changer de volume (sans changer de mélodie).
     *
     * @param vol : valeur du volume (un float entre 0 et 1)
     */
    public void setVolume(float vol) {
        this.m_volume.setVolume(vol);
        FloatControl control = (FloatControl) this.m_clip.getControl(FloatControl.Type.MASTER_GAIN);
        control.setValue(this.m_volume.getVolume());
    }

    /**
     * Ecouter l'enregistrement chargé.
     */
    public void playSound() {
        try {
            this.m_clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Joue en boucle le son chargé.
     */
    public void playLoop() {
        try {
            this.m_clip.start();
            this.m_clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Arrête le son.
     */
    public void stopSound() {
        if (this.m_clip != null && this.m_clip.isRunning()) {
            this.m_clip.stop();
        }
    }
}

