# Checkverse

An Android chess game where you play against anime and game characters. Each has their own Elo, personality and lines.

## Features
- 3-star winning system; undo costs depend on the opponent's personality
- Help from a random character, move history, chat history
- Original ambient music and piece sounds
- Apple-style interface with light and dark themes

## Build (Ubuntu/Debian)
    sudo apt install aapt apksigner zipalign dalvik-exchange android-sdk-platform-23 openjdk-17-jdk-headless
    sh build.sh

The app is a WebView wrapper around `assets/index.html`. Character pictures load online.

Unofficial fan project. Characters and artwork belong to their respective owners.
