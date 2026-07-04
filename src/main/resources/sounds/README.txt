Optional Sound Effects
======================

This folder is where optional .wav sound effects can be placed:

  - click.wav  -> played on every valid cell placement
  - win.wav    -> played when a game ends in a win

The application will run perfectly well without these files. SoundManager
(com.pinnacle.tictactoe.service.SoundManager) checks for their presence at
runtime and silently skips playback if they are missing, so the game never
crashes due to absent audio resources.

To enable sound, simply drop click.wav and win.wav into this directory
(src/main/resources/sounds/) before building the project.
