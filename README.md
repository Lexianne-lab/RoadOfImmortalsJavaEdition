<div align="center">

<img src="banner.png" alt="Road of Immortals Mobile" width="100%">

# 👑 ROAD OF IMMORTALS MOBILE

### *Row your destiny.*

A gacha esports-manager game for Android. Scout legends, build your Main Five, and fight your way to the crown.

![Platform](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Java-native-C764F5?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/status-ALPHA-8A00C4?style=for-the-badge)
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
Every game is played over three phases (early, mid and late) and you need to win two. Pick **Best of 1, 3 or 5** against seven opponents:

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

### 📋 Missions

| Mission | Reward |
|---|---|
| Daily: scout once | 💎 500 |
| Daily: play 1 series | 💎 500 |
| Daily: win 2 series | 💎 400 |
| Daily: beat DLSU or Blacklist | 💎 500 |
| 🗡️ **Giant Slayer:** beat Blacklist in a Bo5 | 💎 3,000 |
| 👑 **Balanghai Pride:** SR+ Esports five in the right roles | 💎 5,000 |
| 👑 **Empress Reign:** SR+ Empress five in the right roles | 💎 5,000 |

Log in each day for 💎 500, and new players start with 💎 6,000.

### 🎬 Cinematic intro
A 19-second opening sequence: studio card, the tagline, a particle build-up and a white flash, then the loading screen before the game eases in. Tap to skip.

---

## 📲 Get the APK

The app is built automatically in the cloud, so you don't need Android Studio.

1. Open the **Actions** tab of this repository.
2. Click the latest **Build APK** run. It should be green ✅.
3. Download **`apk`** under *Artifacts* and unzip it.
4. Open `app-debug.apk` on your phone. Allow *install unknown apps* if asked.

> Each cloud build is signed with a new debug key. If Android refuses to update over an older build, uninstall the old one first. Your save data resets when you do.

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
.github/workflows/              the Build APK workflow
```

Inside the zip: `app/src/main/java/.../MainActivity.java` holds the whole game, with the intro video in `res/raw` and the launcher icons in `res/mipmap-*`.

## 🛣️ Roadmap

- [ ] Season mode: league table, playoffs and an M-Series final
- [ ] MVP stats for every player
- [ ] Block Grind minigame and player training
- [ ] Match predictor
- [ ] Custom player drafting
- [ ] Weekly missions and more achievements
- [ ] Save export and import
- [ ] Sound effects and music for the intro and SSR pulls

---

<div align="center">

**GAMEE × BALANGHAI ESPORTS**

© 2027 · CSU · GAMEE and Balanghai Esports. All rights reserved.

</div>
