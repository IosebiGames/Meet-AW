//ClickSound class: Primary class for playing 'click.wav' sound file.

package com.java.meetaw.backend;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class ClickSound {
	private Clip clip;
	
	public void play() {
	   try {	
          clip = AudioSystem.getClip();
          clip.open(AudioSystem.getAudioInputStream(ClickSound.class.getResource("/res/click.wav")));
          clip.start();
	   }catch(Exception e) {
		   System.out.println("Click sound can't be heard: " + e.getMessage());
	   }
	}
}