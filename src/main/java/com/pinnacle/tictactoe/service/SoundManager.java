package com.pinnacle.tictactoe.service;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * Handles optional sound effects for the game. If a sound resource is
 * missing or the audio subsystem is unavailable, playback is skipped
 * silently so gameplay is never interrupted or crashed by audio issues.
 */
public class SoundManager {

    private static final String CLICK_SOUND_PATH = "/sounds/click.wav";
    private static final String WIN_SOUND_PATH = "/sounds/win.wav";

    public void playClickSound() {
        playSound(CLICK_SOUND_PATH);
    }

    public void playWinSound() {
        playSound(WIN_SOUND_PATH);
    }

    private void playSound(String resourcePath) {
        try (InputStream rawStream = getClass().getResourceAsStream(resourcePath)) {
            if (rawStream == null) {
                // Sound file not bundled; skip gracefully without affecting gameplay.
                return;
            }
            try (InputStream bufferedStream = new BufferedInputStream(rawStream);
                 AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedStream)) {
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | IllegalArgumentException e) {
            // Audio is a non-critical enhancement; never let it crash the game.
        }
    }
}
