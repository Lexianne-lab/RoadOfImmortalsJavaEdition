<div align="center">

<img src="banner.png" alt="Road of Immortals Mobile" width="100%">

# 👑 ROAD OF IMMORTALS MOBILE

### *Row your destiny.*

A gacha esports-manager game for Android. Scout legends, build your Main Five, and fight your way to the crown.

![Platform](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Java-native-C764F5?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/status-BETA-8A00C4?style=for-the-badge)
![Build](https://img.shields.io/badge/build-GitHub%20Actions-FFD700?style=for-the-badge&logo=githubactions&logoColor=black)

</div>

---

## ⚡ The Loop

```mermaid
flowchart LR
  A[🎫 Scout players] --> B[👥 Build your Main Five]
  B --> C[⚔️ Scrims and the Cup]
  C --> D[💎 Earn diamonds]
  D --> A
```

## ✨ Features

### 🎫 Scout and SSR reveals
- **1x scout** for 💎 300, or **10x scout** for 💎 3,000. The 10th pull is always **SR or better**.
- **Pity system:** an SSR is guaranteed within 50 pulls.
- **Duplicates level you up:** each copy gives +1 OVR, up to ★5.
- **SSR pulls get the full show:** a charging orb, screen shake, golden rays, a particle burst and haptic feedback.

| Rarity | Base chance | OVR |
|---|---|---|
| Base | 50% | 80–84 |
| R | 35% | 85–89 |
| SR | 14% | 90–94 |
| **SSR** | **1%** | **95–99** |

### 👥 Roster and chemistry
Fill all five roles: **EXP · Jungle · Mid · Gold · Roam**.

| Rule | Effect |
|---|---|
| Player in the wrong role | −5 OVR |
| 3 or more teammates from one team | +2 team OVR |
| All five from one team | +4 team OVR |

Start as **Balanghai Esports** or **Balanghai Empress**, then recruit rivals from across the league.

### ⚔️ Arena
Every game starts with a **10-ban draft** against the other team, then a live simulation of about three minutes: early, mid and late game, one minute each. Ten role circles (E, J, M, G, R) move on the map while the text box calls each macro and micro play. Pick **Best of 1, 3 or 5** against seven opponents:

| Opponent | OVR |
|---|---|
| Urian Vanguards | 82 |
| UP Maroons | 86 |
| UST Teletigers | 88 |
| ADMU Loyola | 90 |
| NU Bulldogs | 94 |
| DLSU Viridis | 96 |
| **Blacklist Intl** | **98** |

**Strategies** shift your odds between phases:

| Strategy | Boost | Cost |
|---|---|---|
| Balanced | none | none |
| Early aggression | +5 early | −4 late |
| Objective control | +5 mid | −4 early |
| Late game | +5 late | −4 mid |

🏆 **Collegiate Cup:** pay 💎 500 to enter, win three rounds, and take home 💎 3,000.

### 📋 Missions and events
- **Daily, weekly and legacy missions** pay diamonds and XP. Each manager level pays 💎 300, and every 5th level a Golden Ticket (SR or better).
- **Weekly events** rotate every Monday: Violet Storm, Scrim Rush, Road to the Cup, Recycler Rave, Knockout Week, Campus Clash.
- **Two Scout banners**, Balanghai and UAAP. Each has a weekly featured card that takes half of all SR and SSR pulls.
- **Login streak:** 💎 500 on day 1, up to 💎 1,100 and a Golden Ticket on day 7.

### 🤝 Card trade
Two phones on the same Wi-Fi or hotspot swap one reserve card each with a one-time 7-digit code. Codes expire after 5 minutes.

### 🎧 Music
Play mp3 and m4a files from the phone at original quality, or paste a YT Music link.

### 🎬 Intro
CSU GaMEE fades into Balanghai Esports over 10 seconds, with two 8-bit notes. The loading screen follows on black for 7 seconds: the board lights up, the crown lands and the title wipes in. Tap once to skip the logos, again to skip the loading screen.

---

## 📲 Get the APK

1. Open [Releases](https://github.com/Lexianne-lab/RoadOfImmortalsJavaEdition/releases) and download the newest `RoadOfImmortals-b….apk`.
2. Open it on your phone. Allow *install unknown apps* if asked.
3. After that, use **Home → Updates** in the game.

> Alpha builds were signed with throwaway keys, so uninstall any alpha before installing the first Beta. That resets your save once.

### Publishing a new version
1. Once only: in **Settings → Secrets and variables → Actions**, add a secret named `ROI_KEYSTORE` with the Beta signing key.
2. Merge your changes, open **Actions → Build APK → Run workflow**, tick *Publish this build*, and run it on `main`.

Never commit the key or post it anywhere. If it is lost, players must uninstall to update.

## 🖼️ Player art

Player portraits live in the **`players/`** folder at the root of this repository. The build copies them into the app.

Name each file after the player: **lowercase letters and digits only**, with no spaces, dots or accents. The card falls back to a built-in emblem if a PNG is missing.

| Player | File |
|---|---|
| Reizuu | `reizuu.png` |
| Kaldryx. | `kaldryx.png` |
| VYXÉN. | `vyxen.png` |
| ZHILIAN IX. | `zhilianix.png` |

## 🗂️ Project layout

```text
RoadOfImmortals-native.zip      the Android project (Gradle + Java)
players/                        player PNGs, copied into the app on build
assets/heroes/                  draft roster and hero art, add your own heroes here
.github/workflows/              the Build APK workflow
```

Inside the zip: `app/src/main/java/.../MainActivity.java` holds the core screens, with one file per feature beside it (`Draft`, `Sim`, `Match`, `Tunes`, `Weekly`, `Trade`, `TradeNet`, `Updater`). Launcher icons are in `res/mipmap-*`.

## 🛣️ Roadmap

- [ ] Season mode: league table, playoffs and an M-Series final
- [ ] MVP stats for every player
- [ ] Block Grind minigame and player training
- [ ] Match predictor
- [x] Hero drafting
- [x] Weekly missions and events
- [ ] Save export and import
- [ ] Sound effects and music for the intro and SSR pulls

---

<div align="center">

**GAMEE × BALANGHAI ESPORTS**

© 2027 · CSU · GAMEE and Balanghai Esports. All rights reserved.

</div>
