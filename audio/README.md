# Audio

## Game music (`audio/music/`)

Every song in this folder plays in a random order from the moment the game opens. With Shuffle off, they follow the number in the file name. The rest of the name is the title players see. Players can turn it off in the Music tab, or play their own mp3 and m4a files or YT Music links.

| Song | Artist | Source | License |
|---|---|---|---|
| Set It Up | Shane Ivers | [silvermansound.com](https://www.silvermansound.com/free-music/set-it-up) | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| When You See Me Now | HoliznaRAPS | [Free Music Archive](https://freemusicarchive.org/music/holiznaraps/when-you-see-me-now/when-you-see-me-now/) | [CC0 1.0](https://creativecommons.org/publicdomain/zero/1.0/) |
| H O L I Z N A | HoliznaRAPS | [Free Music Archive](https://freemusicarchive.org/music/holiznaraps/h-o-l-i-z-n-a/h-o-l-i-z-n-a/) | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Phases | HoliznaRAPS | [Free Music Archive](https://freemusicarchive.org/music/holiznaraps/phases/phases/) | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Flat Lining (explicit) | HoliznaRAPS | [Free Music Archive](https://freemusicarchive.org/music/holiznaraps/flat-lining/flat-lining/) | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |

Changes: silence at the end was cut, and the songs were set to the same loudness and saved as 64 kbps Opus. Only add a song whose license allows use in a game and in this public repository, and add it to this table.

## Sound effects (`audio/sfx/`)

All generated from scratch for this project with a Python synth script (no samples used). License: CC0.

| File | Used for |
|---|---|
| sfx_hit.ogg | Sword clash on every play in a match |
| sfx_boom.ogg | Heavy impact: each SR/SSR clue (rising pitch), card reveal, bad plays, game and series results, recycler |
| sfx_whoosh.ogg | Pack and match start |
| sfx_notes.ogg | Two 8-bit notes on the Balanghai Esports logo in the intro |
| sfx_reward.ogg | Chime of the reward pop-up |
| sfx_pop.ogg | Each item that lands in the reward pop-up |
| sfx_tap.ogg | Every button, tab and card you tap |
| sfx_ok.ogg | Main (gold) buttons and the main button of a pop-up |
| sfx_back.ogg | Back, Close, Cancel and similar buttons |
| sfx_bells.ogg | Sleigh bells when a Christmas player is claimed |
| sfx_ur_rise.ogg | UR pull: heartbeat and rising fire before the burst |
| sfx_ur_burst.ogg | UR pull: the burst, with a choir chord |
| sfx_amethyst_rise.ogg, sfx_amethyst_burst.ogg | Amethyst Wonder pull: growing crystals and glass chords, then the crystal breaks |
| sfx_glory_rise.ogg, sfx_glory_burst.ogg | Eternal Glory pull: choir, drums and brass, then the fanfare |
| sfx_coe_rise.ogg | Card of Eternity pull: three knocks on the doors and a rising chord before the burst |
| sfx_coe_skill.ogg | A manager uses their Immortal Skill, and the card lands in the pull |
| sfx_gun_*.ogg | One gunshot for each FPS gun. The rest of the file name is the gun's name in small letters without signs: AK-47 is `sfx_gun_ak47.ogg`. A new gun in `Fps.KITS` needs a file here |

`ur_plus.ogg` is the sound of the whole UR+ pull (23.5 seconds): the first 9.5 seconds play under the film. It is made the same way. License: CC0.
