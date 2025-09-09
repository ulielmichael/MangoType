package GEngine;

/**
 * Sounds defines object that...
 * @author uliel | 02/06/2024
 */

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;

/**
 * Sound - for playing music files.
 * @author ILAN PERETZ | 11/03/2024
 */
public class Sound 
{
    private Clip clip; 
    private boolean loop;
   
    public Sound(String filename) 
    {
        try
        {
            clip = AudioSystem.getClip();  
            clip.open(AudioSystem.getAudioInputStream(Sound.class.getResource(filename)));
            clip.addLineListener(new LineListener()
            {
                @Override
                public void update(LineEvent event)
                {
                    if (event.getType() == LineEvent.Type.STOP)
                    {
                        if(!loop)
                            clip.setMicrosecondPosition(0);
                    }
                }
            });
             
        } 
        catch (Exception e)
        {
            System.err.println("Error loading sound " + filename + " problem!");
            System.exit(0);
        }
    }
    
    // Play forver (loop)
    public void playLoop()
    {
        loop = true;
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        clip.start();
    }

    // Stop play
    public void stop()
    {
        clip.stop();
    }

    // Play only once
    public void play()
    {
        clip.start();
    }
}
