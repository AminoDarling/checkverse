<div align="center">

# ♟️ Checkverse

**An Android chess game where strategy meets storytelling — play against anime & game characters, each with their own Elo, personality, and voice.**

[![Platform](https://img.shields.io/badge/platform-Android-green.svg?style=flat-square&logo=android)](https://developer.android.com)
[![License](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)
[![Build](https://img.shields.io/badge/build-passing-brightgreen.svg?style=flat-square)](build.sh)
[![Version](https://img.shields.io/badge/version-1.0.0-orange.svg?style=flat-square)](https://github.com/AminoDarling/checkverse/releases)

[Features](#-features) • [Screenshots](#-screenshots) • [Installation](#-installation) • [Building](#-building-from-source) • [Characters](#-meet-the-characters) • [Credits](#-credits--acknowledgments)

</div>

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| **🎭 Character Roster** | Battle unique anime & game characters — each with distinct Elo ratings, playstyles, and personality-driven dialogue |
| **⭐ 3-Star Victory System** | Earn up to 3 stars per match based on performance; undo moves at a cost that scales with your opponent's personality |
| **💬 Dynamic Dialogue** | Characters react to the game state with contextual lines — taunts, encouragement, strategic commentary |
| **🎵 Immersive Audio** | Original ambient soundtrack + crisp piece movement sounds for a premium feel |
| **🌓 Dual Themes** | Beautiful Apple-inspired light & dark modes with smooth transitions |
| **📜 Move & Chat History** | Full game replay with move notation and character dialogue log |
| **🤝 Assist System** | Call on a random ally character for a hint when you're stuck |
| **📱 WebView Architecture** | Lightweight wrapper around a polished HTML5/JS chess engine in `assets/index.html` |

---

## 📸 Screenshots

<div align="center">

| Light Theme | Dark Theme | Character Select | In-Game Dialogue |
|:---:|:---:|:---:|:---:|
| ![Light](screenshots/light-theme.png) | ![Dark](screenshots/dark-theme.png) | ![Select](screenshots/character-select.png) | ![Dialogue](screenshots/dialogue.png) |

*Add screenshots to `screenshots/` folder to showcase the app*

</div>

---

## 📥 Installation

### Quick Install (APK)
1. Download the latest `ChessVsAnime.apk` from [Releases](https://github.com/AminoDarling/checkverse/releases)
2. Enable **Install from Unknown Sources** in Android Settings
3. Install and play!

### Requirements
- Android 6.0 (API 23) or higher
- Internet connection (for character artwork loading)
- ~50 MB storage space

---

## 🛠 Building from Source

### Prerequisites (Ubuntu/Debian)
```bash
sudo apt update && sudo apt install \
  aapt apksigner zipalign \
  default-jdk android-sdk-platform-23
```

> **Note:** You'll need `dalvik-exchange` (dx) for DEX conversion. On newer systems, `d8` from Android Build Tools works as a drop-in replacement.

### Build Commands
```bash
# Clone the repository
git clone https://github.com/AminoDarling/checkverse.git
cd checkverse

# Make build script executable and run
chmod +x build.sh
./build.sh
```

### Build Output
| File | Description |
|------|-------------|
| `ChessVsAnime.apk` | Unsigned, unaligned debug APK |
| `build/aligned.apk` | Zipaligned release-ready APK |
| `build/base.apk` | Intermediate build artifact |

### Signing for Release
```bash
# Generate a keystore (one-time)
keytool -genkey -v -keystore key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias checkverse

# Sign & verify
apksigner sign --ks key.jks --out ChessVsAnime-signed.apk build/aligned.apk
apksigner verify ChessVsAnime-signed.apk
```

---

## 🎮 Meet the Characters

Each opponent brings a unique challenge:

| Character | Elo | Archetype | Personality |
|-----------|-----|-----------|-------------|
| **Character A** | 1200 | The Tactician | Calculating, precise, respects good play |
| **Character B** | 1500 | The Aggressor | Bold, talkative, punishes passivity |
| **Character C** | 1800 | The Prodigy | Quiet confidence, devastating endgames |
| **Character D** | 2100 | The Grandmaster | Enigmatic, philosophical, near-perfect |

*Character roster expands with updates. Artwork loads dynamically from online sources.*

---

## 🏗 Project Structure

```
checkverse/
├── assets/
│   └── index.html          # Core chess engine (HTML5/JS/WebView)
├── src/
│   └── MainActivity.java   # Android WebView wrapper + native bridges
├── res/
│   ├── drawable-*/         # App icons (adaptive + legacy)
│   └── values/             # Themes, strings, colors
├── build/                  # Build intermediates & outputs
├── build.sh                # Automated build script
├── AndroidManifest.xml     # App permissions & configuration
├── key.jks                 # Debug signing keystore
└── ChessVsAnime.apk        # Prebuilt release APK
```

### Architecture Overview
```
┌─────────────────────────────────────────┐
│           Android App (Java)            │
│  ┌───────────────────────────────────┐  │
│  │       WebView (Chrome Engine)     │  │
│  │  ┌─────────────────────────────┐  │  │
│  │  │   assets/index.html         │  │  │
│  │  │  • Chess.js (logic)         │  │  │
│  │  │  • Character System         │  │  │
│  │  │  • UI & Theming             │  │  │
│  │  │  • Audio Engine             │  │  │
│  │  └─────────────────────────────┘  │  │
│  └───────────────────────────────────┘  │
└─────────────────────────────────────────┘
```

---

## 🎨 Theming & Customization

The app uses CSS custom properties for seamless light/dark switching:

```css
:root {
  --bg-primary: #fafafa;
  --bg-surface: #ffffff;
  --text-primary: #1a1a1a;
  --accent: #007aff;
  --piece-light: #f5f5f5;
  --piece-dark: #333333;
}

[data-theme="dark"] {
  --bg-primary: #1c1c1e;
  --bg-surface: #2c2c2e;
  --text-primary: #f5f5f5;
  --accent: #0a84ff;
  --piece-light: #e8e8e8;
  --piece-dark: #1a1a1a;
}
```

Modify `assets/index.html` to add new themes or tweak the color palette.

---

## 📄 License

This project is licensed under the **MIT License** — see [LICENSE](LICENSE) for details.

> **Disclaimer:** *Checkverse is an unofficial fan project. All characters, artwork, names, and associated intellectual property belong to their respective owners. This project is not affiliated with, endorsed by, or sponsored by any rights holders.*

---

## 🤝 Contributing

Contributions are welcome! Whether it's:
- 🐛 Bug reports & feature requests
- 🎨 New character dialogue & personalities
- ♟️ Chess engine improvements
- 🎵 Audio assets or theme variants
- 📱 Platform optimizations

Please open an issue first to discuss significant changes.

---

## 🙏 Credits & Acknowledgments

| Asset | Source |
|-------|--------|
| **Chess Logic** | [chess.js](https://github.com/jhlywa/chess.js) by Jeff Hlywa |
| **Character Artwork** | Respective anime/game franchises (loaded dynamically) |
| **Audio** | Original compositions + royalty-free sources |
| **Icons** | Material Design / Custom adaptive icons |
| **Inspiration** | Chess.com, Lichess, and the fighting game community |

---

<div align="center">

**Made with ♟️ and ❤️ by [AminoDarling](https://github.com/AminoDarling)**

[⬆ Back to Top](#-checkverse)

</div>